package es.ucm.camelup.logic.managers;

import es.ucm.camelup.logic.exceptions.PositionAlreadyHasTile;
import es.ucm.camelup.logic.exceptions.TileException;
import es.ucm.camelup.logic.exceptions.TilePositionNotChanged;
import es.ucm.camelup.logic.gameObjects.Tile;

import java.util.HashMap;
import java.util.Map;

/**
 * Clase encargada de almacenar las losetas
 */
public class TileManager {
	Map<Integer, Tile> tiles; // diccionario de losetas con clave posición

    public TileManager() {
        this.tiles = new HashMap<>();
    }
    
    public void addTile(Tile tile) throws TileException {
        if (tile.player.getTilePosition().equals(tile.position)) {
            // el orden importa
            throw new TilePositionNotChanged(tile.position);
        }
        if (tiles.get(tile.position) != null) {
            throw new PositionAlreadyHasTile(tile.position + 1);
        }

        if (tile.player.placedTile()) {
            moveTile(tile.player.getTilePosition(), tile.position);
        } else {
            tiles.put(tile.position, tile);
        }
    }

    /**
     * Mueve la loseta existente a otra posición
     * @param oldPos posición actual
     * @param newPos posición deseada
     */
    public void moveTile(Integer oldPos, Integer newPos) {
        Tile tile = tiles.get(oldPos);
        tiles.put(oldPos, null);
        tiles.put(newPos, tile);
    }
    
    public Tile tileInPosition(int posicion) {
    	return tiles.get(posicion);
    }
    
    public void recibirRecompensa(int posicion) {
    	if(tiles.get(posicion) != null) {
    		//De momento hacemos que añada 1 moneda, da igual el numero de camellos que la pisen.
    		tiles.get(posicion).player.addMoney(1);
    	}
    }
  
}   


