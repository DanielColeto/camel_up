package es.ucm.camelup.logic.gameObjects;

public class Tile {
	/* 
	 * *Clase que representa las fichas colocadas
	 */
	public boolean ahead;
	public Player player;
	private int position;
	
	public Tile(int posicion, boolean ahead) {
		this.position = posicion;
		this.ahead = ahead;
	}
	
	public int getPosition() {
    	return this.position;
    }
    public void setPosition(int position) {
    	this.position = position;
    }
}