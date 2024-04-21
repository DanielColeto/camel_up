package es.ucm.camelup.logic.events;

/**
 * Evento que indica que un camello ha pisado la loseta de un jugador
 */
public class TilePressedEvent extends Event {
    public String playerId;
    public Integer reward;

    public TilePressedEvent(String playerId, Integer reward) {
        this.playerId = playerId;
        this.reward = reward;
    }
}
