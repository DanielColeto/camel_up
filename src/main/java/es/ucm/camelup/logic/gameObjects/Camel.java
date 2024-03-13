package es.ucm.camelup.logic.gameObjects;

import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

public class Camel {
    /**
     * Clase que representa el camello
     */

    public CamelColor color;
    public int position;
    public int altura;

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
}
