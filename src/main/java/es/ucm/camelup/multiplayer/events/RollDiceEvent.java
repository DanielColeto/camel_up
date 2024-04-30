package es.ucm.camelup.multiplayer.events;

// accion de tirar dado
public class RollDiceEvent extends ClientActionEvent {
    public RollDiceEvent(String playerId) {
        super(playerId);
    }
}
