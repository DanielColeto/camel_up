package es.ucm.camelup.logic.gameObjects;

import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

public class Camel {
    /**
     * Clase que representa el camello
     */
	//f
    public CamelColor color;
    public int position;
    public int altura;
    public boolean hasMooved;

    public Camel(CamelColor color) {
        this(color, 0, 0);  
    }
    
    public Camel(CamelColor color, int altura) {
        this(color, altura, 0);
    }
    
    public Camel(CamelColor color, int altura, int posicion) {    
    	this.color = color;
        this.position = posicion;
        this.altura = altura;
        this.hasMooved = false;
    }

    
    
    public void avanzar(int nCasillas) {
    	this.position += nCasillas;
    }
    
    public void retroceder(int nCasillas) {
    	if(this.position >= nCasillas) {
    		this.position -= nCasillas;
    	}
    	else {
    		this.position = 0;
    	} 	
    }
    
    public int getPosition() {
    	return this.position;
    }
    
    public void setPosition(int newPosition) {
    	this.position = newPosition;
    }
    
    public int getAltura() {
    	return this.altura;
    }
    
    public void setAltura(int newAltura) {
    	this.position = newAltura;
    }
    
    public boolean getHasMooved() {
    	return this.hasMooved;
    }
    
    public void setHasMooved(boolean ok) {
    	this.hasMooved = ok;
    }
    
    
}
