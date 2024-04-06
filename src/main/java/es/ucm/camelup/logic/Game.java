package es.ucm.camelup.logic;

import es.ucm.camelup.logic.events.*;
import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import es.ucm.camelup.logic.gameObjects.structures.CamelStack;
import es.ucm.camelup.logic.managers.BetManager;
import es.ucm.camelup.logic.managers.CamelManager;
import es.ucm.camelup.logic.managers.PlayerManager;
import es.ucm.camelup.view.GameView;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class Game implements EventListener {
    /**
     * Clase que representa el Juego
     */
    private int currentStage;  // Número de la etapa actual
    private CamelManager camelManager;
    private PlayerManager playerManager;
    private BetManager betManager;
    private GameView gameView;

    List<EventListener> observadores = new ArrayList<>();

    public Game(Integer playerCount, GameView gameView) {
        this.playerManager = new PlayerManager(playerCount);
        this.camelManager = new CamelManager();
        camelManager.subscribe(this);
        this.betManager = new BetManager(camelManager, playerManager);
        this.gameView = gameView;
        currentStage = 1;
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

    public void rollDice() {
        // Logica de tirar dado
    	playerManager.rollMoney();
    	camelManager.tirarDado();
        playerManager.nextPlayer();
    }

    /**
     * Apostar partida
     */
    public boolean placeGameBet(CamelColor color, boolean forWin) {
        boolean success = betManager.placeGameBet(color, forWin);
        if (success) {
            playerManager.nextPlayer();
        }
        return success;
    }
    
    public List<Player> getPlayers(){
    	return playerManager.getPlayers();
    }
    /**
     * Para el final de partida de momento comprobamos las apuestas de partida
     * y pintamos en un recuadro al camello ganador y al perdedor.
     * */
    public void endGame(Camel winner, Camel loser) {
    	betManager.checkGameBets(winner.color, loser.color);
    	gameView.addEndPane(winner, loser);
    }


    @Override
    public void update(Event event) {
        if (event instanceof AllCamelsMovedEvent) {
            nextStage();
            notifyObservers(new StageEndedEvent(currentStage));
        } else if (event instanceof GameEndedEvent ev) {
            endGame(ev.winner, ev.loser);
        } else if (event instanceof CamelMovedEvent) {
            // pasamos evento a los demás
            notifyObservers(event);
        }
    }
    
    public List<Player> getWinner() {
    	return playerManager.getWinner();
    }
}
