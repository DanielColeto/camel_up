package es.ucm.camelup.multiplayer.events;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

public class RoundBetEvent extends ClientActionEvent {
	private CamelColor camelColor;
    
	public RoundBetEvent(String playerId, CamelColor camelColor) {
        super(playerId);
        this.camelColor = camelColor;
    }

	public CamelColor getCamelColor() {
		return camelColor;
	}
}
