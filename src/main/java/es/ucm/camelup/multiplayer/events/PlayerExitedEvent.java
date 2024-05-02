package es.ucm.camelup.multiplayer.events;

import es.ucm.camelup.logic.events.Event;
// Evento para notificar que el jugador abandonó la partida
public class PlayerExitedEvent extends Event {
    public String playerAlias;
    public String playerId;
    public PlayerExitedEvent() {}
    public PlayerExitedEvent(String playerAlias, String playerId) {
        this.playerAlias = playerAlias;
        this.playerId = playerId;
    }
}
