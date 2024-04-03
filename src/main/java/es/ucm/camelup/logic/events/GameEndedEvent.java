package es.ucm.camelup.logic.events;

import es.ucm.camelup.logic.gameObjects.Camel;

public class GameEndedEvent extends Event {
    // Fin del juego
    public Camel winner;
    public Camel loser;

    public GameEndedEvent(Camel winner, Camel loser) {
        this.winner = winner;
        this.loser = loser;
    }
}
