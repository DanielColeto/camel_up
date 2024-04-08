package es.ucm.camelup.logic.exceptions;

/**
 * Excepción que indica un problema con las losetas
 */
public class TileException extends Exception{
    public TileException(String message) {
        super(message);
    }
}
