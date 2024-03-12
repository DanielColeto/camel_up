package es.ucm.camelup.logic.gameObjects.enums;

import java.awt.Color;
import java.lang.String;

public enum CamelColor {
    /**
     * Colores de los camellos
     */
    RED("camello_rojo.gif", "camello_rojo_arriba.gif"),
    PURPLE("camello_morado.gif", "camello_morado_arriba.gif"),
    GREEN("camello_verde.gif", "camello_verde_arriba.gif"),
    BLUE("camello_azul.gif", "camello_azul_arriba.gif"),
    WHITE("camello_blanco.gif", "camello_blanco_arriba.gif");
    public final String fileNameSuelo;
    public final String fileNameArriba;
	CamelColor(String fileNameSuelo, String fileNameArriba) {
			this.fileNameSuelo = fileNameSuelo;
			this.fileNameArriba = fileNameArriba;
	}
}
