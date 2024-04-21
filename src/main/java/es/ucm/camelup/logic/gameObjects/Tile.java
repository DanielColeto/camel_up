package es.ucm.camelup.logic.gameObjects;

import java.util.Objects;

public class Tile {
	/* 
	 * *Clase que representa las fichas colocadas
	 */
	public Boolean ahead;
	public String playerId;
	public Integer position;

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		Tile tile = (Tile) o;
		return Objects.equals(ahead, tile.ahead) && Objects.equals(playerId, tile.playerId) && Objects.equals(position, tile.position);
	}
}