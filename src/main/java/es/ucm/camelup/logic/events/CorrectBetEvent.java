package es.ucm.camelup.logic.events;

/**
 * Evento que indica que el jugador ha acertado una apuesta y recibe la recompensa
 */
public class CorrectBetEvent extends Event {
    public String playerId;
    public Integer reward;

    public CorrectBetEvent(String playerId, Integer reward) {
        this.playerId = playerId;
        this.reward = reward;
    }
}
