package es.ucm.camelup.logic.gameObjects.enums;

import java.awt.Color;

public enum CamelColor {
    /**
     * Colores de los camellos
     */
    RED, YELLOW, GREEN, BLUE, PURPLE;
    
    
    public static Color enumAColor(CamelColor color) {
    	Color res;
    	if(color == CamelColor.RED){
    		res = new Color(255,0,0);
    	}
    	else if(color == CamelColor.YELLOW) {
    		res = new Color(255,255,0);
    	}
    	else if(color == CamelColor.GREEN) {
    		res = new Color(0,255,0);
    	}
    	else if(color == CamelColor.BLUE) {
    		res = new Color(0,0,255);
    	}
    	else {
    		res = new Color(255,255,0);
    	}
    	
    	return res;
    }
}
