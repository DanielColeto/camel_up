package es.ucm.camelup.logic.gameObjects.enums;

import java.awt.Color;
import java.lang.String;

public enum CamelColor {
    /**
     * Colores de los camellos
     */
    RED("./imagenes/imagenes_camellos/camello_rojo.gif", "./imagenes/imagenes_camellos/camello_rojo_arriba.gif"), 
    PURPLE("./imagenes/imagenes_camellos/camello_morado.gif", "./imagenes/imagenes_camellos/camello_morado_arriba.gif"), 
    GREEN("./imagenes/imagenes_camellos/camello_verde.gif", "./imagenes/imagenes_camellos/camello_verde_arriba.gif"), 
    BLUE("./imagenes/imagenes_camellos/camello_azul.gif", "./imagenes/imagenes_camellos/camello_azul_arriba.gif"), 
    WHITE("./imagenes/imagenes_camellos/camello_blanco.gif", "./imagenes/imagenes_camellos/camello_blanco_arriba.gif");
    private String path;
    private String path_arriba;
	CamelColor(String path, String path_arriba) {
			this.path = path;
			this.path_arriba = path_arriba;
	}

	public String getPath_abajo() {
		return path;
	}
	public String getPath_arriba() {
		return path_arriba;
	}
    
   
}
