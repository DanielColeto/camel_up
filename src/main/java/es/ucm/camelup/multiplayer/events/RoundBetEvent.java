package es.ucm.camelup.multiplayer.events;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

public class RoundBetEvent extends ClientActionEvent {
	private CamelColor camelColor;
	private boolean forWin;
    
	public RoundBetEvent(String playerId, CamelColor camelColor, boolean forWin) {
        super(playerId);
        this.camelColor = camelColor;
        this.forWin = forWin;
    }

	public CamelColor getCamelColor() {
		return camelColor;
	}

	public boolean isForWin() {
		return forWin;
	}
}
