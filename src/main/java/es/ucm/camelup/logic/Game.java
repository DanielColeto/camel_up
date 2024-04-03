package es.ucm.camelup.logic;

import es.ucm.camelup.logic.events.AllCamelsMovedEvent;
import es.ucm.camelup.logic.events.Event;
import es.ucm.camelup.logic.events.EventListener;
import es.ucm.camelup.logic.events.GameEndedEvent;
import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import es.ucm.camelup.logic.gameObjects.structures.CamelStack;
import es.ucm.camelup.logic.managers.BetManager;
import es.ucm.camelup.logic.managers.CamelManager;
import es.ucm.camelup.logic.managers.PlayerManager;
import es.ucm.camelup.view.GameView;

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

    public Game(Integer playerCount, GameView gameView) {
        this.playerManager = new PlayerManager(playerCount);
        this.camelManager = new CamelManager();
        camelManager.subscribe(this);
        this.betManager = new BetManager(camelManager, playerManager);
        this.gameView = gameView;
        currentStage = 1;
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
        camelManager.tirarDado();
        playerManager.rollMoney();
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
    
    public List<CamelColor> remainingColorCamelsToMove(){
    	
    	return camelManager.getRemainingCamelColorsToMove();
    }

    @Override
    public void update(Event event) {
        if (event instanceof AllCamelsMovedEvent) {
            nextStage();
        } else if (event instanceof GameEndedEvent ev) {
            endGame(ev.winner, ev.loser);
        }
    }
}
