package es.ucm.camelup.multiplayer.events;

public class PutTileEvent extends ClientActionEvent {
	private Integer casilla;
	private boolean ahead;
    
	public PutTileEvent(String playerId, Integer casilla, boolean ahead) {
        super(playerId);
        this.casilla = casilla;
        this.ahead = ahead;
    }

	public Integer getCasilla() {
		return casilla;
	}

	public boolean isAhead() {
		return ahead;
	}

}
