package es.ucm.camelup.multiplayer.events;

import es.ucm.camelup.logic.events.Event;

// evento que indica que se ha conectado un nuevo jugador
public class NewClientConnectedEvent extends Event {
    public String playerAlias;
    public String playerIp;

    public NewClientConnectedEvent(String playerAlias, String playerIp) {
        this.playerAlias = playerAlias;
        this.playerIp = playerIp;
    }
}
