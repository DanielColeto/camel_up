package es.ucm.camelup.logic.managers;

import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

import java.util.*;

//f
public class CamelManager {
    /**
     * Clase encargada de gestionar las operaciones
     * directamente relacionadas con los camellos
     */

	private Map<Integer, Deque<Camel>> camels; // el primero de deque(first) es el de más abajo
	private List<Camel> camelArray;
    
    public CamelManager() {
    	this.camelArray = new LinkedList<>();
		this.camels = new HashMap<>();
		initialFill();
    }

	/**
	 * Relleno inicial fixme tiene que ser random
	 */
	public void initialFill() {
		addCamel(new Camel(CamelColor.GREEN,0));
		addCamel(new Camel(CamelColor.PURPLE, 0));
		addCamel(new Camel(CamelColor.WHITE,4));
		addCamel(new Camel(CamelColor.RED,4));
		addCamel(new Camel(CamelColor.BLUE, 15));
	}

	protected void clearCamels() {
		// para unit testing solo
		camelArray.clear();
		camels.clear();
	}

	/**
	 * Los camellos con sus posiciones y apilamientos
	 */
	public Map<Integer, Deque<Camel>> getCamels() {
		return camels;
	}

	/**
	 * Añade el camello al juego teniendo el cuenta el apilamiento
	 * @param camel - el camello que se añade
	 */
	public void addCamel(Camel camel) {
		// Añadimos al array
		camelArray.add(camel);

		// Añadimos al map
		if (!camels.containsKey(camel.getPosition()) || camels.get(camel.getPosition()).isEmpty()) {
			// No hay ninguno en esa posición
			Deque<Camel> stacked = new ArrayDeque<>();
			stacked.addFirst(camel);
			camels.put(camel.getPosition(), stacked);
		} else {
			// Ya hay algunos en esa posición - añadimos al final
			camels.get(camel.getPosition()).addLast(camel);
		}
    }


	/**
	 * Mueve el camello a la posición indicada,
	 * aplicando la física de apilamientos
	 * @param camel - el camello que se moverá
	 * @param newPosition - la nueva posición del camello
	 */
    public void moveCamel(Camel camel, int newPosition) {
		// Marcador de movimiento
		camel.setHasMoved(true);
		// el origen, la pila en la posición del camello
		Deque<Camel> from = camels.get(camel.getPosition());
		// sacamos la pila de camellos que se moverá
		// (el camello seleccionado y los que estan encima)
		Deque<Camel> moveStack = new ArrayDeque<>();
		detachCamels(from, camel, moveStack, newPosition);

		// el destino
		Deque<Camel> to = camels.get(newPosition);
		if (!camels.containsKey(newPosition) || to.isEmpty()) {
			// No hay nadie en esa posición, le asginamos la pila moveStack
			camels.put(newPosition, moveStack);
		} else {
			// Añadimos elementos de moveStack al final del stack existente
			to.addAll(moveStack);
		}
	}

	/**
	 * Saca de la pila from una pila de camellos formada por el limite y los que estan por encima de este
	 * Ejemplo:
	 * 			1 (last)
	 * 			2
	 * from =	3 (first)
	 * limit = 2
	 * to = vacio
	 * 							 1 (last)
	 * result -> from = 3, to =  2 (first)
	 * @param from de donde se mueven
	 * @param limit camello que será el último en dejar from, empezando desde el último elemento
	 * @param to adonde se moverán los camellos
	 * @param newPosition la nueva posición de los camellos para consistencia de información
	 */
	private void detachCamels(Deque<Camel> from, Camel limit, Deque<Camel> to, int newPosition) {
		Camel c = from.pollLast();
		// Mientras no hemos llegado al camello limite, seguir sacando camellos
		while (!from.isEmpty() && !c.equals(limit)) {
			c.setPosition(newPosition);
			to.addFirst(c);
			c = from.pollLast();
		}
		c.setPosition(newPosition);
		to.addFirst(c); // añadimos el camello límite
	}

    public int getCamelsRemainingToMove() {
        int remainingCamels = 0;
        // Itera sobre la lista de camellos
        for (Camel camel : camelArray) {
            // Verifica si el camello no se ha movido en este turno
            if (!camel.getHasMoved()) {
                // Incrementa el contador de camellos restantes por mover
                remainingCamels++;
            }
        }
        return remainingCamels;
    }
    
    public void resetHasMoved() {
        for (Camel cam : camelArray) {
            cam.setHasMoved(false);
        }
    }
    
    // selecciona del array de camellos todos los que tienen el valor hasMOved a false y los introduce en un nuevo array que contiene los camellos que aun no se han movido
    public List<Camel> getUnmovedCamels() {
        List<Camel> unmovedCamels = new ArrayList<>();
        for (Camel camel : camelArray) {
            if (!camel.getHasMoved()) {
                unmovedCamels.add(camel);
            }
        }
        return unmovedCamels;
    }
    //de la lista de los camellos que aun no se han movido selecciona uno aleatorio
    public Camel selectRandomUnmovedCamel() {
        List<Camel> unmovedCamels = getUnmovedCamels();
        if (!unmovedCamels.isEmpty()) {
            Random random = new Random();
            int randomIndex = random.nextInt(unmovedCamels.size());
            return unmovedCamels.get(randomIndex);
        }
        return null; // No hay camellos disponibles para mover
    }
    //tira el dado y mueve al camello que se ha introducido
    public void tirarDado() {
    	 // Generar un número aleatorio entre 1 y 3 para determinar la cantidad de casillas a mover
        Camel selectedCamel = selectRandomUnmovedCamel();
		if (selectedCamel != null) {
			Random random = new Random();
			int steps = random.nextInt(3) + 1;

			// Calcular la nueva posición del camello
			int newPosition = selectedCamel.getPosition() + steps;

			//mover el camello
			moveCamel(selectedCamel, newPosition);
			if (getCamelsRemainingToMove() == 0) {
				// fin de etapa
				resetHasMoved();
			}
		}
    }
}

