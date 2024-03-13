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
        camelManager.addCamel(new Camel(CamelColor.GREEN, 0));
        camelManager.addCamel(new Camel(CamelColor.RED, 1));
        camelManager.addCamel(new Camel(CamelColor.BLUE, 1));
    }

    @Test
    public void moveTest() {
        Camel camel1 = new Camel(CamelColor.BLUE, 0);
        Camel camel2 = new Camel(CamelColor.GREEN, 1);
        camelManager.addCamel(camel1);
        camelManager.addCamel(camel2);
        camelManager.moveCamel(camel1, 2);
        assertEquals(2, camel1.getPosition());
    }

    @Test
    public void moveStackedTest() {
        Camel camel1 = new Camel(CamelColor.BLUE, 0);
        Camel camel2 = new Camel(CamelColor.GREEN, 0);
        camelManager.addCamel(camel1);
        camelManager.addCamel(camel2);
        camelManager.moveCamel(camel1, 2);
        assertEquals(2, camel2.getPosition());
    }

    @Test
    public void remainingTest() {
        Camel camel1 = new Camel(CamelColor.BLUE, 0);
        Camel camel2 = new Camel(CamelColor.GREEN, 1);
        camelManager.addCamel(camel1);
        camelManager.addCamel(camel2);
        camelManager.moveCamel(camel1, 2);
        assertEquals(1, camelManager.getCamelsRemainingToMove());
    }
}