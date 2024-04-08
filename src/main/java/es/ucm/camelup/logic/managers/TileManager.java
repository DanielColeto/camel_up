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
    
    public boolean addTile(int posicion, Tile tile) {
    	Tiles[posicion] = tile;
    	return true;
    }
    
    public boolean moveTile(int posicion, Tile tile) {
    	Tiles[tile.getPosition()] = null;
    	Tiles[posicion] = tile;
    	return true;
    }
  
}   


