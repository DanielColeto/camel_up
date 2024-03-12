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
        this(color, 0);
        
        
    }
    
    public Camel(CamelColor color, int altura) {
        
    	this.color = color;
        this.position = 0;
        this.altura = altura;
        
        
    }
    /*
    public String getImagePath() {
    	if (altura > 0) {
    		
    	}
    }
    */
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
    
    public void setposition(int newPosition) {
    	this.position = newPosition;
    }
    
    
}
