package es.ucm.camelup.logic.gameObjects;

import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

public class Camel {
    /**
     * Clase que representa el camello
     */
	//f
    public CamelColor color;
    private int position;
    public boolean hasMoved;

    public Camel(CamelColor color) {
        this(color, 0);
    }
    
    public Camel(CamelColor color, int posicion) {
    	this.color = color;
        this.position = posicion;
        this.hasMoved = false;
    }
    
    public int getPosition() {
    	return this.position;
    }
    public void setPosition(int position) {
    	this.position = position;
    }
    public boolean getHasMoved() {
    	return this.hasMoved;
    }
    
    public void setHasMoved(boolean hasMoved) {
    	this.hasMoved = hasMoved;
    }
}
