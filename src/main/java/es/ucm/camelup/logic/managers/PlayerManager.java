package es.ucm.camelup.logic.managers;

import es.ucm.camelup.logic.gameObjects.Player;

import java.util.ArrayList;
import java.util.List;

public class PlayerManager {
    /**
     * Clase encargada de gestionar las operaciones con los jugadores
     * (turnos, monedas)
     */

    private List<Player> players;
    private Integer curentPlayer;

    public PlayerManager(Integer playerCount) {
        this.players = new ArrayList<>();
        init(playerCount);
    }

    /**
     * Inicializa la lista de jugadores
     * @param playerCount numero de jugadores
     */
    private void init(Integer playerCount) {
        for (int i = 0; i < playerCount; i++) {
            players.add(new Player("Player " + (i + 1)));
        }
        // fixme decide who is first ... no hace falta
        this.curentPlayer = 0;
    }

    public Player getCurrPlayer() {
        return players.get(curentPlayer);
    }

    /**
     * Cambia el turno al siguiente jugador
     */
    public void nextPlayer() {
        curentPlayer = (curentPlayer + 1) % players.size();
    }
}
