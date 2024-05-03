package es.ucm.camelup.logic;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import es.ucm.camelup.logic.events.*;
import es.ucm.camelup.logic.exceptions.TileException;
import es.ucm.camelup.logic.exceptions.TilePlacedOnCamel;
import es.ucm.camelup.logic.gameObjects.Bet;
import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.Tile;
import es.ucm.camelup.logic.gameObjects.structures.CamelStack;
import es.ucm.camelup.logic.managers.BetManager;
import es.ucm.camelup.logic.managers.CamelManager;
import es.ucm.camelup.logic.managers.PlayerManager;
import es.ucm.camelup.logic.managers.TileManager;
import es.ucm.camelup.logic.snapshot.GameSnapshot;
import es.ucm.camelup.logic.snapshot.Snapshotable;
import es.ucm.camelup.multiplayer.client.Cliente;
import es.ucm.camelup.multiplayer.events.RollDiceEvent;
import es.ucm.camelup.multiplayer.events.PutTileEvent;
import es.ucm.camelup.multiplayer.events.RoundBetEvent;
import es.ucm.camelup.multiplayer.events.GameBetEvent;
import es.ucm.camelup.multiplayer.events.ChatMessageEvent;
import es.ucm.camelup.view.GameView;
import utils.Pair;

import javax.swing.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static es.ucm.camelup.properties.GameProperties.SAVE_DIR;


public class Game implements EventListener, Snapshotable<GameSnapshot> {
    /**
     * Clase que representa el Juego
     */
    private int currentStage = 1;  // Número de la etapa actual
    private CamelManager camelManager;
    private PlayerManager playerManager;
    private BetManager betManager;
    private TileManager tileManager;
    private GameView gameView;
    private boolean gameEnded = false;
    private Cliente cliente;

    List<EventListener> observadores = new ArrayList<>();

    public Game(List<Player> jugadores, GameView gameView, Long seed, Cliente cliente) {
        this.playerManager = new PlayerManager(jugadores);
        this.tileManager = new TileManager();
        this.camelManager = new CamelManager(tileManager, seed);
        camelManager.subscribe(this);
        this.betManager = new BetManager();
        betManager.subscribe(playerManager);
        tileManager.subscribe(playerManager);
        this.gameView = gameView;
        this.cliente = cliente;
    }

    public void subscribe(EventListener el) {
        if (!observadores.contains(el))
            observadores.add(el);
    }

    /*public void unsubscribe(EventListener el) {
        observadores.remove(el);
    }*/

    public void notifyObservers(Event ev) {
        for (EventListener el: observadores) {
            el.update(ev);
        }
    }

    public boolean isOnline() {
        return cliente != null;
    }
    
    public int getCurrentStage() {
        return currentStage;
    }

    public void nextStage() {
        currentStage++;
    }

    public Player getCurrPlayer() {
        return playerManager.getCurrPlayer();
    }

    public Map<Integer, CamelStack> getCamels() {
        return camelManager.getCamels();
    }  
    
    public int getNumUnmovedCamels() {
		return camelManager.getNumUnmovedCamels();
	}
    
    public List<Camel> getOrderedCamelList() {
		return camelManager.getOrderedCamelList();
	}
	

    public Pair<String, Integer> rollDice() {
        // Logica de tirar dado
    	playerManager.rollMoney();
    	Pair<String, Integer> pair = camelManager.tirarDado();

        if (currClientTurn()) {
            cliente.sendPackage(new RollDiceEvent(getCurrPlayer().getPlayerId()));
        	cliente.sendPackage(new ChatMessageEvent("JUEGO", cliente.getPlayerAlias() + " ha tirado el dado"));
        }

        playerManager.nextPlayer();
        return pair;
    }

    // Devuelve true si el cliente actual tiene el turno (para ONLINE solo)
    private boolean currClientTurn() {
        return cliente != null && getCurrPlayer().getNetworkIdentifier().equals(cliente.getNetworkIdentifier());
    }

    /**
     * Apostar partida
     * @param bet apuesta a añadir
     * @return devuelve true si no hay errores
     */
    public boolean placeGameBet(Bet bet) {
        bet.playerId = getCurrPlayer().getPlayerId(); // especifica dueño de la apuesta
        boolean success = betManager.placeGameBet(bet);
        if (success) {
        	if (currClientTurn()) {
            	cliente.sendPackage(new GameBetEvent(bet.playerId, bet.camelColor, bet.forWin));
            	cliente.sendPackage(new ChatMessageEvent("JUEGO", cliente.getPlayerAlias() + " ha apostado por partida"));
            }
            playerManager.nextPlayer();
        }
        return success;
    }

    /**
     * Apostar ronda
     * @param bet apuesta a añadir
     * @return devuelve true si no hay errores
     
    */
    public boolean placeRoundBet(Bet bet) {
        bet.playerId = getCurrPlayer().getPlayerId(); // especifica dueño de la apuesta
        boolean success = betManager.placeRoundBet(bet);
        if (success) {
        	if (currClientTurn()) {
            	cliente.sendPackage(new RoundBetEvent(bet.playerId, bet.camelColor));
            	cliente.sendPackage(new ChatMessageEvent("JUEGO", cliente.getPlayerAlias() + " ha apostado por ronda"));

            }
            playerManager.nextPlayer();
        }
        return success;
    }
    
    public void addTile(Tile tile) throws TileException
    {
        if (!camelManager.positionHasCamel(tile.position)) {
            tileManager.addTile(tile, getCurrPlayer());
            if (currClientTurn()) {
            	cliente.sendPackage(new PutTileEvent(getCurrPlayer().getPlayerId(), tile.position, tile.ahead));
            	cliente.sendPackage(new ChatMessageEvent("JUEGO", cliente.getPlayerAlias() + " ha puesto una loseta"));
            }
            playerManager.nextPlayer();
        } else {
            // si hay un camello en esa posición
            throw new TilePlacedOnCamel(tile.position);
        }
    }
    
    public List<Player> getPlayers(){
    	return playerManager.getPlayers();
    }
    /**
     * Para el final de partida de momento comprobamos las apuestas de partida
     * y pintamos en un recuadro al camello ganador y al perdedor.
     * */
    public void endGame(Camel winner, Camel runnerUp, Camel loser) {
        betManager.checkRoundBets(winner.color, runnerUp.color);
        betManager.clearRoundBets();
        betManager.checkGameBets(winner.color, loser.color);
    	gameView.addEndPane(winner, loser);
    }

    /**
     * Fin de ronda
     */
    public void endRound(Camel winner, Camel runnerUp) {
        betManager.checkRoundBets(winner.color, runnerUp.color);
        betManager.clearRoundBets();
        notifyObservers(new StageEndedEvent(currentStage));
    }


    @Override
    public void update(Event event) {
        if (event instanceof AllCamelsMovedEvent ev) {
            nextStage();
            endRound(ev.winner, ev.runnerUp);
        } else if (event instanceof GameEndedEvent ev) {
        	this.gameEnded = true;
            endGame(ev.winner, ev.runnerUp, ev.loser);
        } else if (event instanceof CamelMovedEvent) {
            // pasamos evento a los demás
            notifyObservers(event);
        }
    }
    
    public List<Player> getWinner() {
    	return playerManager.getWinner();
    }
    /*
    public void restartGame() {
    	Integer numPlayers = playerManager.getPlayers().size();
    	GameView newGameView = new GameView(numPlayers);
    	new Game(numPlayers, newGameView);
    	newGameView.repaintViews();
    }
	*/
    
    public Tile tileInPosition(int position) {
    	return tileManager.tileInPosition(position);
    }


    public void saveGame(String nombrePartida) throws IOException {
        GameSnapshot snapshot = getSnapshot();
        Gson gson = new Gson();
        String json = gson.toJson(snapshot);

        try {
            File outFile = new File(SAVE_DIR);
            if (!outFile.exists()){
                outFile.mkdirs();
            }
            BufferedWriter writer = new BufferedWriter(new FileWriter(SAVE_DIR + nombrePartida));
            writer.write(json);

            writer.close();
        } catch (IOException e) {
            throw new IOException("Error en la escritura del archivo " + SAVE_DIR + nombrePartida);
        }
    }

    public void loadGame(String nombrePartida) throws IOException {
        Gson gson = new Gson();
        GameSnapshot snapshot = gson.fromJson(new JsonReader(new FileReader(SAVE_DIR + nombrePartida)), GameSnapshot.class);
        setFromSnapshot(snapshot);
    }

    @Override
    public GameSnapshot getSnapshot() {
        GameSnapshot snapshot = new GameSnapshot();
        snapshot.currStage = currentStage;
        snapshot.playersSnapshot = playerManager.getSnapshot();
        snapshot.camelsSnapshot = camelManager.getSnapshot();
        snapshot.betsSnapshot = betManager.getSnapshot();
        snapshot.tilesSnapshot = tileManager.getSnapshot();

        return snapshot;
    }
    @Override
    public void setFromSnapshot(GameSnapshot snapshot) {
        currentStage = snapshot.currStage;
        playerManager.setFromSnapshot(snapshot.playersSnapshot);
        camelManager.setFromSnapshot(snapshot.camelsSnapshot);
        betManager.setFromSnapshot(snapshot.betsSnapshot);
        tileManager.setFromSnapshot(snapshot.tilesSnapshot);
    }
    /*
    public boolean currentPlayerIsBot(){
    	return this.playerManager.getCurrPlayer().isBot();
    }
    */
    public void checkBots() {
    	if(this.getCurrPlayer().isBot()) {
    		/*
    		try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			*/
    		int accionAleatoria = this.playerManager.accionBot(this);
    		
    		
    		
    		Timer swingTimer = new Timer(1000, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                	if(accionAleatoria == 0) {
            			gameView.botRollDice();
            		}
            		else if(accionAleatoria == 1) {
            			gameView.botApostarRonda();
            		}
            		else if(accionAleatoria == 2) {
            			gameView.botApostarPartida();
            		}
            		else if(accionAleatoria == 3){
            			gameView.botPonerLoseta();
            		}
                    
                	((Timer) e.getSource()).stop();
                }
            });

    		swingTimer.start();
    		
    		
    		
    	}
    }
    
    public boolean isGameEnded() {
    	return this.gameEnded;
    }
    public Cliente getCliente() {
        return cliente;
    }
}
