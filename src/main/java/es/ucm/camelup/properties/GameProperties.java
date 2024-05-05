package es.ucm.camelup.properties;

import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

import java.awt.*;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class GameProperties {
    /**
     * Propiedades del juego
     */

    public static final String GAME_TITLE = "CAMEL UP 2024";
    public static final String GAME_ALIAS = "CUP24";
    public static final String FONT_FAMILY = Font.SERIF;
    public static final Integer DEF_PLAYER_COUNT = 2;
    // BOARD
    public static final Integer NUM_CELLS = 16;
    public static final Integer NUM_CELLS_PAGE = 8;
    public static final Integer NUM_PAGES = 2;
    // CAMELS
    public static final CamelColor[] DEFAULT_CAMELS =
            {CamelColor.GREEN, CamelColor.PURPLE, CamelColor.WHITE, CamelColor.RED, CamelColor.BLUE};
    public static final String CAMEL_IMAGES_FOLDER = "/imagenes/imagenes_camellos/";
    
    public static final Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
    //Tamaño de las celdas.
    public static final int CELL_SIZE = (dim.width / NUM_CELLS_PAGE) - 5;

    // DADO
    public static final int MAX_STEPS = 3;
    public static final int MIN_STEPS = 1;

    // APUESTAS
    public static final int MAX_ROUND_BETS_CAMEL = 3;

    // Guardar/Cargar partidas
    public static final String SAVE_DIR = "saved/";
    public static final int MAX_SAVED = 5;
    private static final String SAVE_FORMAT = "HH_mm_ss__dd_MM_uuuu";
    public static final DateTimeFormatter SAVE_FORMATTER = DateTimeFormatter.ofPattern(SAVE_FORMAT).withZone(ZoneId.systemDefault() );

    // Colores
    public static final Color DARK_ORANGE = new Color(234,210,175);
    public static final Color LIGHT_ORANGE = new Color(250,235,190);

    // ONLINE

    public static final Integer PORT = 9999;
}
