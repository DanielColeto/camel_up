package es.ucm.camelup.logic.exceptions;

/**
 * Excepcion que indica que la loseta se quiere poner al lado de otra
 */
public class AdjacentTiles extends TileException {
    public AdjacentTiles(Integer position) {
        // position - posición de la loseta adyacente
        super("<html>No se pueden colocar 2 losetas seguidas. Ya hay una loseta en la posición " + (position + 1) + "</html>");
    }
}
