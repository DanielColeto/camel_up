package es.ucm.camelup.logic.gameObjects;

import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CamelTest {
    private Camel camel;

    /**
     * Inicializa el camello para los test
     */
    @Before
    public void initialize() {
        this.camel = new Camel(CamelColor.GREEN, 0);
    }

    /**
     * Prueba que la posición inicial es la casilla 0
     */
    @Test
    public void testGetPosition() {
        assertEquals(camel.getPosition(), 0);
    }
    
    @Test
    public void testHasMoved() {
    	this.camel.setHasMoved(true);
    	assertEquals(true, this.camel.getHasMoved());
    }
}