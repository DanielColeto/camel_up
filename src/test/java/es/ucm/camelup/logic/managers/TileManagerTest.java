package es.ucm.camelup.logic.managers;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

import java.util.List;

import es.ucm.camelup.logic.exceptions.TileException;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.Tile;

import es.ucm.camelup.logic.gameObjects.structures.CamelsContainer;

public class TileManagerTest {
	private TileManager tileManager;
	 @Before
	 public void setUp() {
	     this.tileManager = new TileManager();
	 }
	
	 @Test
	 public void noTileInPos() {
		 assertEquals(null, tileManager.tileInPosition(5));
	 }

	 @Test
	 public void addTileTest() {
		 Player player = new Player("Jugador Prueba");
		 Tile tile = new Tile();
		 tile.player = player;
		 tile.position = 2;
		 tile.ahead = true;
		 try {
			this.tileManager.addTile(tile);
		} catch (TileException e) {
			// TODO Auto-generated catch block
			assertEquals(true, false);
		}		 
		 assertEquals(tile, tileManager.tileInPosition(2));
	 }
	
	 
}
