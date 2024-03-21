package es.ucm.camelup.logic.managers;

import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BetManager {
    /**
     * Clase encargada de gestionar las apuestas
     * (por etapa, por partida)
     */

    private Map<CamelColor, List<Player>> gameBets;
    private CamelManager camelManager;
    private PlayerManager playerManager;
    public BetManager(CamelManager camelManager, PlayerManager playerManager) {
        this.camelManager = camelManager;
        this.playerManager = playerManager;
        this.gameBets = new HashMap<>();
    }

    /**
     * Apuesta por partida
     */
    public void placeGameBet(CamelColor color) {
        Player player = playerManager.getCurrPlayer();
        if (gameBets.containsKey(color)) {
            if (gameBets.get(color).contains(player)) {
                return; // jugador ya apoosto por este camello
            } else {
                // insertamos al final de la lista
                gameBets.get(color).add(player);
            }
        } else {
            List<Player> pls = new ArrayList<>();
            pls.add(player);
            gameBets.put(color, pls);
        }
    }

    /**
     * Apuesta por ronda
     */
    public void placeRoundBet() {

    }
}
