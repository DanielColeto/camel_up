
package es.ucm.camelup.logic.managers;
import es.ucm.camelup.logic.exceptions.PositionAlreadyHasTile;
import es.ucm.camelup.logic.exceptions.TileException;
import es.ucm.camelup.logic.exceptions.TilePositionNotChanged;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.Tile;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

public class TileManagerTest {
    private TileManager tileManager;

    @Before
    public void setUp() {
        this.tileManager = new TileManager();
    }

    /**
     * Usuario intenta mover su loseta en el mismo sitio
     */
    @Test(expected = TilePositionNotChanged.class)
    public void addTileTest1() throws TileException {
        Player player = new Player("pl1");
        player.setTilePosition(0);
        Tile tile1 = new Tile();
        tile1.player = player;
        tile1.position = 0;
        tile1.ahead = true;
        tileManager.addTile(tile1);
    }

    /**
     * Solapamiento de dos losetas
     */
    @Test(expected = PositionAlreadyHasTile.class)
    public void addTileTest2() throws TileException {
        Player pl1 = new Player("pl1");
        Tile tile1 = new Tile();
        tile1.player = pl1;
        tile1.position = 0;
        tile1.ahead = true;

        tileManager.addTile(tile1);

        Player pl2 = new Player("pl2");
        Tile tile2 = new Tile();
        tile2.player = pl2;
        tile2.position = 0;
        tile2.ahead = true;


        // debe fallar porque ya está puesta tile1
        tileManager.addTile(tile2);
    }

    /**
     * Movimiento de la loseta existente
     */
    @Test
    public void addTileTest3() throws TileException {
        Player pl1 = new Player("pl1");
        Player pl2 = new Player("pl2");
        Tile tile1 = new Tile();
        tile1.player = pl1;
        tile1.position = 0;
        tile1.ahead = true;
        tileManager.addTile(tile1);
        pl1.setTilePosition(tile1.position);

        Tile tile2 = new Tile();
        tile2.player = pl1;
        tile2.position = 3;
        tile2.ahead = false;

        tileManager.addTile(tile2);
        pl1.setTilePosition(tile2.position);

        Tile tile3 = new Tile();
        tile3.player = pl2;
        tile3.position = 0;
        tile3.ahead = true;

        // ahora se puede poner en esa posición, pues se ha movido
        tileManager.addTile(tile3);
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
