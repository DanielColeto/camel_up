package es.ucm.camelup.logic.events;

/**
 * Evento que indica que el jugador ha fallado una apuesta y tiene que pagar una deuda
 */
public class FailBetEvent extends Event {
    public String playerId;
    public Integer fine;

    public FailBetEvent(String playerId, Integer fine) {
        this.playerId = playerId;
        this.fine = fine;
    }
}
