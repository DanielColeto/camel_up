package es.ucm.camelup.logic.events;

import es.ucm.camelup.logic.gameObjects.Camel;

public class AllCamelsMovedEvent extends Event {
    // Todos los camellos se han movido - cambiar de etapa
    public Camel winner;
    public Camel runnerUp;

    public AllCamelsMovedEvent(Camel winner, Camel runnerUp) {
        this.winner = winner;
        this.runnerUp = runnerUp;
    }
}
