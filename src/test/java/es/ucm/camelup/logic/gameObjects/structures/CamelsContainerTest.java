package es.ucm.camelup.logic.gameObjects.structures;

import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CamelsContainerTest {
    private CamelsContainer camelsContainer;
    @Before
    public void setUp() {
        this.camelsContainer = new CamelsContainer();
    }
    @Test
    public void addTest() {
        // simple insercion de camellos
        camelsContainer.addCamel(new Camel(CamelColor.GREEN, 0));
        camelsContainer.addCamel(new Camel(CamelColor.RED, 1));
        camelsContainer.addCamel(new Camel(CamelColor.BLUE, 1));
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
}