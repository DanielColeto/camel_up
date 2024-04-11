package es.ucm.camelup.logic.exceptions;


/**
 * Excepcion que indica que ya existe un camello
 * en la posición en la cual se quiere colocar la loseta
 */
public class TilePlacedOnCamel extends TileException{
    public TilePlacedOnCamel(Integer position) {
        super("<html>Hay un camello en la posición " + (position + 1) +". No se pudo poner la loseta</html>");
    }
}
