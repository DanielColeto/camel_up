package es.ucm.camelup.logic.exceptions;

/**
 * Excepcion que indica que la loseta no se ha cambiado(ni posición ni sentido)
 */
public class TileNotChanged extends TileException {
    public TileNotChanged(Integer position) {
        super("<html>No se ha realizado ninguna acción a la loseta de la posición w" + (position + 1) +".<br>(cambio de movimiento/sentido)</html>");
    }
}
