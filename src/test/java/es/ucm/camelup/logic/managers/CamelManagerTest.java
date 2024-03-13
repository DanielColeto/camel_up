package es.ucm.camelup.logic.managers;

import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CamelManagerTest {
    private CamelManager camelManager;
    @Before
    public void setUp() {
        this.camelManager = new CamelManager();
        camelManager.clearCamels();
    }
    @Test
    public void addTest() {
        // simple insercion de camellos
        camelManager.addCamel(new Camel(CamelColor.GREEN, 0));
        camelManager.addCamel(new Camel(CamelColor.RED, 1));
        camelManager.addCamel(new Camel(CamelColor.BLUE, 1));
    }

    @Test
    public void moveTest() {
        // movimiento simple
        Camel camel1 = new Camel(CamelColor.BLUE, 0);
        Camel camel2 = new Camel(CamelColor.GREEN, 1);
        camelManager.addCamel(camel1);
        camelManager.addCamel(camel2);
        camelManager.moveCamel(camel1, 2);
        assertEquals(2, camel1.getPosition());
    }

    @Test
    public void move2StackedTest() {
        // movimiento en pila
        Camel camel1 = new Camel(CamelColor.BLUE, 0);
        Camel camel2 = new Camel(CamelColor.GREEN, 0);
        camelManager.addCamel(camel1);
        camelManager.addCamel(camel2);
        camelManager.moveCamel(camel1, 2);
        assertEquals(2, camel2.getPosition());
    }

    @Test
    public void move3StackedTest() {
        // una pila se apila sobre otra
        Camel camel1 = new Camel(CamelColor.GREEN, 0);
        Camel camel2 = new Camel(CamelColor.GREEN, 0);
        Camel camel3 = new Camel(CamelColor.GREEN, 1);
        Camel camel4 = new Camel(CamelColor.GREEN, 1);
        camelManager.addCamel(camel1);
        camelManager.addCamel(camel2);
        camelManager.addCamel(camel3);
        camelManager.addCamel(camel4);
        camelManager.moveCamel(camel1, 1);
        camelManager.moveCamel(camel3, 2);
        assertEquals(2, camel4.getPosition());
        assertEquals(2, camel2.getPosition());
    }

    @Test
    public void remainingTest() {
        // numero de camellos que faltan por mover
        Camel camel1 = new Camel(CamelColor.BLUE, 0);
        Camel camel2 = new Camel(CamelColor.GREEN, 1);
        camelManager.addCamel(camel1);
        camelManager.addCamel(camel2);
        camelManager.moveCamel(camel1, 2);
        assertEquals(1, camelManager.getCamelsRemainingToMove());
    }
}