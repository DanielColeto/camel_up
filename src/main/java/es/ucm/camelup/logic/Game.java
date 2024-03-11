package es.ucm.camelup.logic;

import es.ucm.camelup.logic.gameObjects.Camel;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Game {
    /**
     * Clase que representa el Juego
     */
	
	private static int TOTALCAMELLOS = 5;
	
    private Integer playerCount;
    private int currentStage;  // Número de la etapa actual
    private Map<Integer, List<Camel>> camelPositions;
    private Map<Integer, Integer> camelMovesInStage;  // Contador de movimientos por etapa
    
    public Game(Integer playerCount) {
        this.playerCount = playerCount;
        currentStage = 1;
        camelPositions = new HashMap<>();
        camelMovesInStage = new HashMap<>();
    }
    
 // Método auxiliar para obtener la posición actual de un camello
    private int getCurrentPosition(Camel camel) {
        // Itera a través del mapa de posiciones para encontrar la posición del camello
        for (Map.Entry<Integer, List<Camel>> entry : camelPositions.entrySet()) {
            // Verifica si la lista de camellos en la posición actual contiene al camello
            if (entry.getValue().contains(camel)) {
                // Devuelve la posición actual si se encuentra el camello
                return entry.getKey();
            }
        }
        // Devuelve -1 si el camello no está en ninguna posición registrada
        return -1;
    }
    
 // Método auxiliar para eliminar un camello de una posición específica
    private void removeCamelFromPosition(Camel camel, int position) {
        // Verifica si la posición es válida (diferente de -1)
        if (position != -1) {
            // Obtiene la lista de camellos en la posición actual
            List<Camel> camelsAtPosition = camelPositions.get(position);
            // Verifica si la lista no es nula
            if (camelsAtPosition != null) {
                // Elimina el camello de la lista en la posición actual
                camelsAtPosition.remove(camel);
                // Verifica si la lista está vacía después de la eliminación
                if (camelsAtPosition.isEmpty()) {
                    // Elimina la entrada del mapa si no hay más camellos en esa posición
                    camelPositions.remove(position);
                }
            }
        }
    }
    
    public void moveCamel(Camel camel, int newPosition) {
        // Obtiene la posición actual del camello
        int currentPosition = getCurrentPosition(camel);
        // Elimina el camello de su posición actual
        removeCamelFromPosition(camel, currentPosition);
        // Obtiene la lista de camellos en la nueva posición o crea una nueva lista si no existe
        List<Camel> camelsAtNewPosition = camelPositions.getOrDefault(newPosition, new LinkedList<>());
        // Agrega el camello a la lista en la nueva posición
        camelsAtNewPosition.add(camel);
        // Actualiza el mapa de posiciones con la nueva lista de camellos en la nueva posición
        camelPositions.put(newPosition, camelsAtNewPosition);
        // Incrementa el contador de movimientos en la etapa actual
        int currentMoves = camelMovesInStage.getOrDefault(currentStage, 0);
        camelMovesInStage.put(currentStage, currentMoves + 1);
    }
    
    public int getCurrentStage() {
        return currentStage;
    }
    
    public int getCamelsRemainingInStage() {
        // Obtiene el número de movimientos realizados en la etapa actual
        int movesMadeInStage = camelMovesInStage.getOrDefault(currentStage, 0);
        // Calcula y devuelve la cantidad de camellos que aún no han realizado su movimiento
        int remainingCamels = TOTALCAMELLOS - movesMadeInStage;
        // Asegura que la cantidad de camellos restantes esté en el rango [0, totalCamels]
        return Math.min(TOTALCAMELLOS, Math.max(0, remainingCamels));
    }
}
