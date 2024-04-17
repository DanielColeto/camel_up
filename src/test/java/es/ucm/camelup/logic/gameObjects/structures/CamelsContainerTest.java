package es.ucm.camelup.logic.gameObjects.structures;

import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.Tile;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import org.junit.Before;
import org.junit.Test;

import java.util.List;
import java.util.Random;

import static org.junit.Assert.assertEquals;

public class CamelsContainerTest {
    private CamelsContainer camelsContainer;
    @Before
    public void setUp() {
        this.camelsContainer = new CamelsContainer(new Random());
    }
    @Test
    public void addTest() {
        // simple insercion de camellos
        camelsContainer.addCamel(new Camel(CamelColor.GREEN, 0));
        camelsContainer.addCamel(new Camel(CamelColor.RED, 1));
        camelsContainer.addCamel(new Camel(CamelColor.BLUE, 1));
        assertEquals(2, camelsContainer.getCamels().size());
        //2 porque solo hay 2 claves, al haber camellos en 2 posiciones
    }

    @Test
    public void moveTest() {
        // movimiento simple
        Camel camel1 = new Camel(CamelColor.BLUE, 0);
        Camel camel2 = new Camel(CamelColor.GREEN, 1);
        camelsContainer.addCamel(camel1);
        camelsContainer.addCamel(camel2);
        camelsContainer.moveCamel(camel1, 2);
        assertEquals(2, camel1.getPosition());
    }

    @Test
    public void move2StackedTest() {
        // movimiento en pila
        Camel camel1 = new Camel(CamelColor.BLUE, 0);
        Camel camel2 = new Camel(CamelColor.GREEN, 0);
        camelsContainer.addCamel(camel1);
        camelsContainer.addCamel(camel2);
        camelsContainer.moveCamel(camel1, 2);
        assertEquals(2, camel2.getPosition());
    }

    @Test
    public void move3StackedTest() {
        // una pila se apila sobre otra
        Camel camel1 = new Camel(CamelColor.GREEN, 0);
        Camel camel2 = new Camel(CamelColor.GREEN, 0);
        Camel camel3 = new Camel(CamelColor.GREEN, 1);
        Camel camel4 = new Camel(CamelColor.GREEN, 1);
        camelsContainer.addCamel(camel1);
        camelsContainer.addCamel(camel2);
        camelsContainer.addCamel(camel3);
        camelsContainer.addCamel(camel4);
        camelsContainer.moveCamel(camel1, 1);
        camelsContainer.moveCamel(camel3, 2);
        assertEquals(2, camel4.getPosition());
        assertEquals(2, camel2.getPosition());
    }
    
    @Test
    public void remainingTest() {
        // numero de camellos que faltan por mover
        Camel camel1 = new Camel(CamelColor.BLUE, 0);
        Camel camel2 = new Camel(CamelColor.GREEN, 1);
        camelsContainer.addCamel(camel1);
        camelsContainer.addCamel(camel2);
        camelsContainer.moveCamel(camel1, 2);
        assertEquals(1, camelsContainer.getNumUnmovedCamels());
    }

    @Test
    public void getOrderedCamelListTest1() {
        // prueba de lista de camellos ordenados sin mover
        Camel camel1 = new Camel(CamelColor.BLUE, 0);
        Camel camel2 = new Camel(CamelColor.GREEN, 1);
        camelsContainer.addCamel(camel1);
        camelsContainer.addCamel(camel2);
        List<Camel> list = camelsContainer.getOrderedCamelList();
        assertEquals(list.get(0).color, CamelColor.BLUE); // el ultimo es AZUL
        assertEquals(list.get(1).color, CamelColor.GREEN);
    }

    @Test
    public void getOrderedCamelListTest2() {
        // prueba de lista de camellos ordenados moviendo un camello
        Camel camel1 = new Camel(CamelColor.BLUE, 0);
        Camel camel2 = new Camel(CamelColor.GREEN, 1);
        camelsContainer.addCamel(camel1);
        camelsContainer.addCamel(camel2);
        camelsContainer.moveCamel(camel1, 2); // avanzamos AZUL, es primero
        List<Camel> list = camelsContainer.getOrderedCamelList();
        assertEquals(list.get(0).color, CamelColor.GREEN); // el ultimo es VERDE
        assertEquals(list.get(1).color, CamelColor.BLUE);
    }
    
    @Test
    public void getLoserTest() {
    	Camel camel1 = new Camel(CamelColor.BLUE, 5);
        Camel camel2 = new Camel(CamelColor.GREEN, 8);
        camelsContainer.addCamel(camel1);
        camelsContainer.addCamel(camel2);
        assertEquals(camel1, camelsContainer.getLoser());
    }
    
    @Test
    public void getWinnerTest() {
    	Camel camel1 = new Camel(CamelColor.BLUE, 15);
        Camel camel2 = new Camel(CamelColor.GREEN, 15);
        camelsContainer.addCamel(camel1);
        camelsContainer.addCamel(camel2);
        camelsContainer.moveCamel(camel1, 17); 
        camelsContainer.moveCamel(camel2, 17); 
        assertEquals(camel2, camelsContainer.getWinner());
    }
    
    @Test
    public void selectRandomUnmovedCamelsTest() {
    	Camel camel1 = new Camel(CamelColor.BLUE, 2);
        Camel camel2 = new Camel(CamelColor.GREEN, 2);
        camelsContainer.addCamel(camel1);
        camelsContainer.addCamel(camel2);
        assertEquals(true, camelsContainer.getCamels().get(2).contains(camelsContainer.selectRandomUnmovedCamel()));

    }

    /**
     * Salto hacia delante
     */
    @Test
    public void tileJumpTest1() {
        Camel camel1 = new Camel(CamelColor.BLUE, 2);
        Camel camel2 = new Camel(CamelColor.GREEN, 2);
        camelsContainer.addCamel(camel1);
        camelsContainer.addCamel(camel2);
        Tile tile = new Tile();
        tile.position = 2;
        tile.ahead = true;
        camelsContainer.tileJump(tile);

        assertEquals(3, camel1.getPosition());
        assertEquals(3, camel2.getPosition());
    }

    /**
     * Salto hacia atras
     */
    @Test
    public void tileJumpTest2() {
        Camel camel1 = new Camel(CamelColor.BLUE, 2);
        Camel camel2 = new Camel(CamelColor.GREEN, 2);
        camelsContainer.addCamel(camel1);
        camelsContainer.addCamel(camel2);
        Tile tile = new Tile();
        tile.position = 2;
        tile.ahead = false;
        camelsContainer.tileJump(tile);

        assertEquals(1, camel1.getPosition());
        assertEquals(1, camel2.getPosition());
    }

    /**
     * Salto hacia atras con un camello detras
     */
    @Test
    public void tileJumpTest3() {
        Camel camel1 = new Camel(CamelColor.BLUE, 1);
        Camel camel2 = new Camel(CamelColor.GREEN, 2);
        camelsContainer.addCamel(camel1);
        camelsContainer.addCamel(camel2);
        Tile tile = new Tile();
        tile.position = 2;
        tile.ahead = false;
        camelsContainer.tileJump(tile);

        camelsContainer.moveCamel(camel1, 2);
        assertEquals(2, camel1.getPosition());
        // el 2 no se mueve porque estaba por debajo del 1
        assertEquals(1, camel2.getPosition());
    }

    /**
     * Salto hacia delante con un camello delante
     */
    @Test
    public void tileJumpTest4() {
        Camel camel1 = new Camel(CamelColor.BLUE, 1);
        Camel camel2 = new Camel(CamelColor.GREEN, 2);
        camelsContainer.addCamel(camel1);
        camelsContainer.addCamel(camel2);
        Tile tile = new Tile();
        tile.position = 1;
        tile.ahead = true;
        camelsContainer.tileJump(tile);

        camelsContainer.moveCamel(camel2, 3);
        // estan apilados(el 1 sobre el 2), ambos se mueven
        assertEquals(3, camel1.getPosition());
        assertEquals(3, camel2.getPosition());
    }
    
    
    /**
     * Estos test son válidos pero la función no la usamos de momento (a no ser que la recuperemos).
     * /
    /*
    @Test
    public void getUnmovedColorCamelsTest1() {
    	Camel camel1 = new Camel(CamelColor.GREEN, 0);
    	camelsContainer.addCamel(camel1);
    	List<CamelColor> colorSinMover = camelsContainer.getListOfUnmovedColorCamels();
    	assertEquals(true, colorSinMover.contains(CamelColor.GREEN));
    }
    
    @Test
    public void getUnmovedColorCamelsTest2() {
    	//Lista de todos los colores de los camellos
    	List<CamelColor> listaColores = new ArrayList(5);
    	Camel camel1 = new Camel(CamelColor.GREEN, 0);
    	listaColores.add(camel1.color);
    	Camel camel2 = new Camel(CamelColor.RED, 0);
    	listaColores.add(camel2.color);
    	Camel camel3 = new Camel(CamelColor.PURPLE, 0);
    	listaColores.add(camel3.color);
    	Camel camel4 = new Camel(CamelColor.WHITE, 0);
    	listaColores.add(camel4.color);
    	Camel camel5 = new Camel(CamelColor.BLUE, 0);
    	listaColores.add(camel5.color);
    	camelsContainer.addCamel(camel1);
        camelsContainer.addCamel(camel2);
        camelsContainer.addCamel(camel3);
        camelsContainer.addCamel(camel4);
        camelsContainer.addCamel(camel5);
        //Lista de los camellos sin mover. --> Seran todos los colores al principio.
    	List<CamelColor> colorSinMover = camelsContainer.getListOfUnmovedColorCamels();
    	
    	assertEquals(true, listaColores.containsAll(colorSinMover));
    }
    
    @Test
    public void getUnmovedColorCamelsTest3() {
    	//Lista de todos los colores de los camellos
    	List<CamelColor> listaColores = new ArrayList(5);
    	Camel camel1 = new Camel(CamelColor.GREEN, 0);
    	listaColores.add(camel1.color);
    	Camel camel2 = new Camel(CamelColor.RED, 0);
    	listaColores.add(camel2.color);
    	Camel camel3 = new Camel(CamelColor.PURPLE, 0);
    	listaColores.add(camel3.color);
    	Camel camel4 = new Camel(CamelColor.WHITE, 0);
    	//listaColores.add(camel4.color);
    	Camel camel5 = new Camel(CamelColor.BLUE, 0);
    	//listaColores.add(camel5.color);
    	camelsContainer.addCamel(camel1);
        camelsContainer.addCamel(camel2);
        camelsContainer.addCamel(camel3);
        camelsContainer.addCamel(camel4);
        camelsContainer.addCamel(camel5);
        
        camelsContainer.moveCamel(camel4, 2);
        camelsContainer.moveCamel(camel5,  3);
        
        //Lista de los camellos sin mover. 
    	List<CamelColor> colorSinMover = camelsContainer.getListOfUnmovedColorCamels();
    	
    	assertEquals(true, listaColores.containsAll(colorSinMover));
    }
    */
}