package es.ucm.camelup.multiplayer.events;

public class PutTileEvent extends ClientActionEvent {
    public PutTileEvent(String playerId) {
        super(playerId);
    }
}
