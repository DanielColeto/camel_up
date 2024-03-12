package es.ucm.camelup.logic.gameObjects.enums;

import java.awt.Color;

public enum CamelColor {
    /**
     * Colores de los camellos
     */
    RED("./imagenes_camellos/camello_rojo.gif"), PURPLE("./imagenes_camellos/camello_morado_arriba.gif"), GREEN("./imagenes_camellos/camello_verde_arriba.gif"), BLUE("./imagenes_camellos/camello_azul.gif"), WHITE("./imagenes_camellos/camello_blanco_arriba.gif");
    private String path;
	CamelColor(String path) {
			this.path = path;
	}

	public String getPath() {
		return path;
	}
    
    public static Color enumAColor(CamelColor color) {
    	Color res;
    	if(color == CamelColor.RED){
    		res = new Color(255,0,0);
    	}
    	else if(color == CamelColor.PURPLE) {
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
