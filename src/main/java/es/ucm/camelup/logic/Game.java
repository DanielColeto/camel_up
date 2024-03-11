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
    
    public void moveCamel(Camel camel, int newPosition) {
    	// Obtén la lista de camellos en la nueva posición o crea una nueva lista si no existe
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
