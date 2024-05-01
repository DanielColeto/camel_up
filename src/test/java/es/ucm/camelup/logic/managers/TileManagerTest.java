
package es.ucm.camelup.logic.managers;

import es.ucm.camelup.logic.exceptions.AdjacentTiles;
import es.ucm.camelup.logic.exceptions.PositionAlreadyHasTile;
import es.ucm.camelup.logic.exceptions.TileException;
import es.ucm.camelup.logic.exceptions.TileNotChanged;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.Tile;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TileManagerTest {
    private TileManager tileManager;

    @Before
    public void setUp() {
        this.tileManager = new TileManager();
    }

    /**
     * Usuario intenta mover su loseta en el mismo sitio
     */
    @Test(expected = TileNotChanged.class)
    public void addTileTest1() throws TileException {
        Player player = new Player("pl1", 1);
        Tile tile1 = new Tile();
        tile1.position = 0;
        tile1.ahead = true;

        tileManager.addTile(tile1, player);

        Tile tile2 = new Tile();
        tile2.position = 0;
        tile2.ahead = true;

        tileManager.addTile(tile2, player);
    }

    /**
     * Solapamiento de dos losetas
     */
    @Test(expected = PositionAlreadyHasTile.class)
    public void addTileTest2() throws TileException {
        Player pl1 = new Player("pl1", 1);
        Tile tile1 = new Tile();
        tile1.position = 0;
        tile1.ahead = true;

        tileManager.addTile(tile1, pl1);

        Player pl2 = new Player("pl2", 2);
        Tile tile2 = new Tile();
        tile2.position = 0;
        tile2.ahead = true;


        // debe fallar porque ya está puesta tile1
        tileManager.addTile(tile2, pl2);
    }

    /**
     * Movimiento de la loseta existente
     */
    @Test
    public void addTileTest3() throws TileException {
        Player pl1 = new Player("pl1", 1);
        Player pl2 = new Player("pl2", 2);
        Tile tile1 = new Tile();
        tile1.position = 0;
        tile1.ahead = true;
        tileManager.addTile(tile1, pl1);

        Tile tile2 = new Tile();
        tile2.position = 3;
        tile2.ahead = false;

        tileManager.addTile(tile2, pl1);

        Tile tile3 = new Tile();
        tile3.position = 0;
        tile3.ahead = true;

        // ahora se puede poner en esa posición, pues se ha movido
        tileManager.addTile(tile3, pl2);
    }

    /**
     * Usuario intenta cambiar de sentido la loseta colocada
     */
    @Test
    public void addTileTest4() throws TileException {
        Player player = new Player("pl1", 1);
        Tile tile1 = new Tile();
        tile1.position = 0;
        tile1.ahead = true;

        tileManager.addTile(tile1, player);

        Tile tile2 = new Tile();
        tile2.position = 0;
        tile2.ahead = false;

        tileManager.addTile(tile2, player);
    }

    /**
     * Usuario intenta colocar la loseta adyacente a otra existente
     */
    @Test(expected = AdjacentTiles.class)
    public void addTileTest5() throws TileException {
        Player player1 = new Player("pl1", 1);
        Player player2 = new Player("pl2", 2);
        Tile tile1 = new Tile();
        tile1.position = 0;
        tile1.ahead = true;

        tileManager.addTile(tile1, player1);

        Tile tile2 = new Tile();
        tile2.position = 1;
        tile2.ahead = true;

        tileManager.addTile(tile2, player2); // error - 2 losetas seguidas
    }

    /**
     * Usuario intenta colocar la loseta adyacente a otra existente
     */
    @Test(expected = AdjacentTiles.class)
    public void addTileTest6() throws TileException {
        Player player1 = new Player("pl1", 1);
        Player player2 = new Player("pl2", 2);
        Tile tile1 = new Tile();
        tile1.position = 6;
        tile1.ahead = false;

        tileManager.addTile(tile1, player1);

        Tile tile2 = new Tile();
        tile2.position = 5;
        tile2.ahead = true;

        tileManager.addTile(tile2, player2); // error - 2 losetas seguidas
    }

    /**
     * Usuario intenta colocar la loseta adyacente a la SUYA
     */
    @Test
    public void addTileTest7() throws TileException {
        Player player1 = new Player("pl1", 1);
        Tile tile1 = new Tile();
        tile1.position = 6;
        tile1.ahead = false;

        tileManager.addTile(tile1, player1);

        Tile tile2 = new Tile();
        tile2.position = 5;
        tile2.ahead = true;

        tileManager.addTile(tile2, player1);
    }

    /**
     * Usuario intenta colocar la loseta adyacente a la SUYA
     */
    @Test
    public void addTileTest8() throws TileException {
        Player player1 = new Player("pl1", 1);
        Tile tile1 = new Tile();
        tile1.position = 0;
        tile1.ahead = false;

        tileManager.addTile(tile1, player1);

        Tile tile2 = new Tile();
        tile2.position = 1;
        tile2.ahead = true;

        tileManager.addTile(tile2, player1);
    }
  
	 @Test
	 public void noTileInPos() {
		 assertEquals(null, tileManager.tileInPosition(5));
	 }

	 @Test
	 public void addTileTest() {
		 Player player = new Player("Jugador Prueba", 1);
		 Tile tile = new Tile();
		 tile.position = 2;
		 tile.ahead = true;
		 try {
			this.tileManager.addTile(tile, player);
		} catch (TileException e) {
			// TODO Auto-generated catch block
			assertEquals(true, false);
		}		 
		 assertEquals(tile, tileManager.tileInPosition(2));
	 }
	
}
