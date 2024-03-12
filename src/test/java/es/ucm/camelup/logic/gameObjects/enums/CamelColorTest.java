package es.ucm.camelup.logic.gameObjects.enums;

import org.junit.Test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class CamelColorTest {

    /**
     * Comprueba los nombres correctos de los ficheros
     */
    @Test
    public void testFileNames() {
        for (CamelColor color: CamelColor.values()) {
            // para separar en nombre del archivo y extension
            Pattern pattern = Pattern.compile("(.+)\\.(.+)");
            Matcher matcher1 = pattern.matcher(color.fileNameArriba);
            Matcher matcher2 = pattern.matcher(color.fileNameSuelo);
            assertTrue(matcher1.find());
            assertTrue(matcher2.find());
            // extensiones iguales
            assertEquals(matcher1.group(2), matcher2.group(2));
            // nombres empiezan igual
            assertEquals(matcher1.group(1), matcher2.group(1) + "_arriba");
        }
    }

}