package es.ucm.camelup.logic.gameObjects;

import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

public class Camel {
    /**
     * Clase que representa el camello
     */

    private CamelColor color;
    private int position;
    private int altura;

    public Camel(CamelColor color) {
        this.color = color;
        this.position = 0;
        this.altura = 0;
        
        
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
    
    
}
