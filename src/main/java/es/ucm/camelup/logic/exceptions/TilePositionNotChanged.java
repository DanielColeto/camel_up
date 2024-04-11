package es.ucm.camelup.logic.exceptions;

/**
 * Excepcion que indica que la loseta no se ha movido
 */
public class TilePositionNotChanged extends TileException {
    public TilePositionNotChanged(Integer position) {
        super("<html>Su loseta ya estaba puesta en la posición " + (position + 1) +".</html>");
    }
}
