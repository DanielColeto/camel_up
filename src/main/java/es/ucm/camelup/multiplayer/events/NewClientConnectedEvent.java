package es.ucm.camelup.multiplayer.events;

import es.ucm.camelup.logic.events.Event;

// evento que indica que se ha conectado un nuevo jugador
public class NewClientConnectedEvent extends Event {
    public String playerAlias;
    public String networkId;

    public NewClientConnectedEvent(String playerAlias, String networkId) {
        this.playerAlias = playerAlias;
        this.networkId = networkId;
    }
}
