package es.ucm.camelup.properties;

import static es.ucm.camelup.properties.GameProperties.NUM_CELLS_PAGE;

import java.awt.*;

public class GameProperties {
    /**
     * Propiedades del juego
     */

    public static final String GAME_TITLE = "CAMEL UP 2024";
    public static final String GAME_ALIAS = "CUP24";
    public static final String FONT_FAMILY = Font.SERIF;
    public static final Integer DEF_PLAYER_COUNT = 2;
    // BOARD
    public static final Integer NUM_CELLS_PAGE = 8;
    public static final Integer NUM_PAGES = 2;
    // CAMELS
    public static int TOTAL_CAMELLOS = 5;
    public static final String CAMEL_IMAGES_FOLDER = "./imagenes/imagenes_camellos/";
    
    public static final Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
    //Tamaño de las celdas.
    public static final int CELL_SIZE = (dim.width / NUM_CELLS_PAGE) - 5;
}
