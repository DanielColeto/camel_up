package es.ucm.camelup.multiplayer.events;

import es.ucm.camelup.logic.events.Event;
// la accion que ha seleccionado el jugador
public class ClientActionEvent extends Event {
    public String playerId;

    public ClientActionEvent(String playerId) {
        this.playerId = playerId;
    }
}
