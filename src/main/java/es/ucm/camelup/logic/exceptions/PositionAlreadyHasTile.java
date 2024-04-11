package es.ucm.camelup.logic.exceptions;

/**
 * Excepcion que indica que ya existe una loseta en la posición seleccionada
 */
public class PositionAlreadyHasTile extends TileException {
    public PositionAlreadyHasTile(Integer position) {
        super("<html>Ya hay una loseta en la posición " + (position + 1) +".</html>");
    }
}
