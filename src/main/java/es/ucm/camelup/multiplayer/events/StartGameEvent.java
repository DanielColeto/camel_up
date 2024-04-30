package es.ucm.camelup.multiplayer.events;

import es.ucm.camelup.logic.events.Event;
import es.ucm.camelup.logic.gameObjects.Player;

import java.util.List;

// evento que indica que el propietario ha empezado la partida
public class StartGameEvent extends Event {
    public List<Player> players;
    public long seed;
    public StartGameEvent(List<Player> players, long seed) {
        this.players = players;
        this.seed = seed;
    }
}
