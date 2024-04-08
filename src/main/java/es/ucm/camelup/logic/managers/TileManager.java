package es.ucm.camelup.logic.managers;

import es.ucm.camelup.logic.gameObjects.Tile;

public class TileManager {
    /**
     * 
     * 
     */
	Tile Tiles[] = new Tile[16];

    public TileManager() {
    }
    
    public boolean addTile(Tile tile) {
    	Tiles[tile.position] = tile;
    	return true;
    }
    
    public boolean moveTile(int posicion, Tile tile) {
    	Tiles[tile.position] = null;
    	Tiles[posicion] = tile;
    	return true;
    }
  
}   


