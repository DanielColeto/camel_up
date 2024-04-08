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
            // elimina la loseta anterior si existia
            tiles.put(tile.player.getTilePosition(), null);
        }

        tiles.put(tile.position, tile);
    }
    
    public Tile tileInPosition(int posicion) {
    	return tiles.get(posicion);
    }
    
    public Tile recibirRecompensa(int posicion) {
    	Tile tile = tiles.get(posicion);
        if(tile != null) {
    		//De momento hacemos que añada 1 moneda, da igual el numero de camellos que la pisen.
            tile.player.addMoney(1);
    	}

        return tile;
    }
  
}   


