package es.ucm.camelup.logic;

import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import es.ucm.camelup.logic.gameObjects.structures.CamelStack;
import es.ucm.camelup.logic.managers.BetManager;
import es.ucm.camelup.logic.managers.CamelManager;
import es.ucm.camelup.logic.managers.PlayerManager;
import es.ucm.camelup.logic.observers.StageObserver;
import es.ucm.camelup.view.GameView;

import java.util.List;
import java.util.Map;


public class Game {
    /**
     * Clase que representa el Juego
     */
    private int currentStage;  // Número de la etapa actual
    private CamelManager camelManager;
    private PlayerManager playerManager;
    private BetManager betManager;

    public Game(Integer playerCount, GameView gameView) {
        this.playerManager = new PlayerManager(playerCount);
        this.camelManager = new CamelManager(new StageObserver(this), gameView);
        this.betManager = new BetManager(camelManager, playerManager);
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
    public void placeGameBet(CamelColor color) {
        betManager.placeGameBet(color);
        playerManager.nextPlayer();
    }
    
    public List<Player> getPlayers(){
    	return playerManager.getPlayers();
    }
    

}
