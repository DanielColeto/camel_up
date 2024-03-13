package es.ucm.camelup.logic.managers;

import es.ucm.camelup.logic.gameObjects.Camel;


import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.ArrayList;

//f
public class CamelManager {
    /**
     * Clase encargada de gestionar las operaciones
     * directamente relacionadas con los camellos
     */

	private List<Camel> camelArray;
    
    public CamelManager() {
    	this.camelArray = new LinkedList<>();
    }
    
    public void addCamel(Camel camel) {
        camelArray.add(camel);
    }


    public void moveCamel(Camel camel, int newPosition) {
    	if(camel.hasMooved == false) {
    		// Verifica si ya hay camellos en la nueva posición
    		List<Camel> camelsAtNewPosition = new ArrayList<>();

    		for (Camel cam : camelArray) {
    		    if (cam.getPosition() == newPosition) {
    		        camelsAtNewPosition.add(cam);
    		    }
    		}
    		
        	// Si hay camellos en la nueva posición, encuentra la altura más alta
        	int highestHeight = 0;
        	if (!camelsAtNewPosition.isEmpty()) {
        		for (Camel cam : camelsAtNewPosition) {
        			highestHeight = Math.max(highestHeight, cam.getAltura());
        		}
        	int antiguaAltura = camel.getAltura();
        	int antiguaPos = camel.getPosition();
        	camel.setPosition(newPosition);
        	camel.setHasMooved(true);

        	// Incrementa la altura del camello que se está moviendo
        	if(highestHeight != 0) {
        		camel.setAltura(highestHeight + 1);
        	}
        	else {
        		camel.setAltura(highestHeight);
        	}

        	// Mueve todos los camellos que están encima
        	List<Camel> camelsAbove = new ArrayList<>();
        	for (Camel cam : camelArray) {
        	    if (cam.getPosition() == antiguaPos && cam.getAltura() > antiguaAltura) {
        	        camelsAbove.add(cam);
        	    }
        	}
        
        	int currentAltura = camel.getAltura();
        	int currentPos = camel.getPosition();
        	for (Camel camAbove : camelsAbove) {
            	camAbove.setPosition(currentPos);	
            	camAbove.setAltura(currentAltura + 1);
            	currentAltura = camAbove.getAltura() + 1;
        	}
        }
    }
   }

    public int getCamelsRemainingToMove() {
        int remainingCamels = 0;
        // Itera sobre la lista de camellos
        for (Camel camel : camelArray) {
            // Verifica si el camello no se ha movido en este turno
            if (!camel.getHasMooved()) {
                // Incrementa el contador de camellos restantes por mover
                remainingCamels++;
            }
        }
        return remainingCamels;
    }
    
    public void resetHasMoved() {
        for (Camel cam : camelArray) {
            cam.setHasMooved(false);
        }
    }
}

