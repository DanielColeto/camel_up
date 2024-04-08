package es.ucm.camelup.logic.gameObjects.structures;

import es.ucm.camelup.logic.gameObjects.Camel;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/**
 * Estructura de datos que representa la pila de camellos
 */
public class CamelStack extends ArrayDeque<Camel> {
    public CamelStack(Camel camel) {
        super();
        this.add(camel);
    }
    public CamelStack() {
    }


    public void resetHasMoved() {
        this.forEach(cam -> cam.setHasMoved(false));
    }

    public void setAllChildrenPosition(int newPosition) {
        this.forEach(cam -> cam.setPosition(newPosition));
    }

    /**
     * Selecciona del array de camellos todos los que tienen el valor hasMOved a false
     * @return un nuevo array que contiene los camellos que aun no se han movido
      */
    public List<Camel> getUnmovedCamels() {
        List<Camel> unmovedCamels = new ArrayList<>();
        for (Camel camel : this) {
            if (!camel.getHasMoved()) {
                unmovedCamels.add(camel);
            }
        }
        return unmovedCamels;
    }

    /**
     * Saca de la pila from una pila de camellos formada por el limite y los que estan por encima de este
     * Ejemplo:
     * 			1 (last)
     * 			2
     * this =	3 (first)
     * limit = 2
     * result = vacio
     * 							 1 (last)
     * result -> this = 3, result =  2 (first)
     * @param limit camello que será el último en dejar from, empezando desde el último elemento
     * @param newPosition la nueva posición de los camellos para consistencia de información
     * @return pila nueva con los camellos sacdos
     */
    public CamelStack detachCamels(Camel limit, int newPosition) {
        CamelStack result = new CamelStack();
        Camel c = pollLast();
        // Mientras no hemos llegado al camello limite, seguir sacando camellos
        while (!isEmpty() && !c.equals(limit)) {
            c.setPosition(newPosition);
            result.addFirst(c);
            c = pollLast();
        }
        c.setPosition(newPosition);
        result.addFirst(c); // añadimos el camello límite

        return result;
    }
}
