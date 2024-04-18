package es.ucm.camelup.logic.gameObjects.structures;

import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.Tile;
import es.ucm.camelup.logic.snapshot.CamelsSnapshot;
import es.ucm.camelup.logic.snapshot.Snapshotable;

import java.util.*;

public class CamelsContainer implements Snapshotable<CamelsSnapshot> {
    private int camelsCount;
    private int numUnmovedCamels;
    private SortedMap<Integer, CamelStack> camels; // ordenado por posición
    
    
    private Random random;

    public CamelsContainer(Random random) {
        this.camels = new TreeMap<>();
        this.random = random;
        this.numUnmovedCamels = 0;
        this.camelsCount = 0;
    }

    public Map<Integer, CamelStack> getCamels() {
        return camels;
    }

    public int getNumUnmovedCamels() {
        return numUnmovedCamels;
    }

    /**
     * Añade el camello al juego teniendo el cuenta el apilamiento
     * @param camel - el camello que se añade
     */
    public void addCamel(Camel camel) {
        // Añadimos al map
        if (!camels.containsKey(camel.getPosition()) || camels.get(camel.getPosition()).isEmpty()) {
            // No hay ninguno en esa posición
            camels.put(camel.getPosition(), new CamelStack(camel));
        } else {
            // Ya hay algunos en esa posición - añadimos al final
            camels.get(camel.getPosition()).addLast(camel);
        }
        this.numUnmovedCamels++;
        this.camelsCount++;
    }

    //de la lista de los camellos que aun no se han movido selecciona uno aleatorio
    public Camel selectRandomUnmovedCamel() {
        List<Camel> unmovedCamels = getUnmovedCamels();
        if (!unmovedCamels.isEmpty()) {
            int randomIndex = random.nextInt(unmovedCamels.size());
            return unmovedCamels.get(randomIndex);
        }
        return null; // No hay camellos disponibles para mover
    }

    /**
     * Mueve el camello a la posición indicada,
     * aplicando la física de apilamientos
     * @param camel - el camello que se moverá
     * @param newPosition - la nueva posición del camello
     * @return devuelve la altura nueva del camello (empieza desde 0)
     */
    public Integer moveCamel(Camel camel, int newPosition) {
        // Marcador de movimiento
        camel.setHasMoved(true);
        numUnmovedCamels--;
        // el origen, la pila en la posición del camello
        CamelStack from = camels.get(camel.getPosition());
        // sacamos la pila de camellos que se moverá
        // (el camello seleccionado y los que estan encima)
        CamelStack moveStack = from.detachCamels(camel, newPosition);

        // el destino
        CamelStack to = camels.get(newPosition);
        Integer height = 0;
        if (!camels.containsKey(newPosition) || to.isEmpty()) {
            // No hay nadie en esa posición, le asginamos la pila moveStack
            camels.put(newPosition, moveStack);
        } else {
            // Añadimos elementos de moveStack al final del stack existente
            to.addAll(moveStack);
            height = to.size() - 1;
        }

        return height;
    }

    /**
     * Salto sobre la loseta
     */
    public void tileJump(Tile tile) {
        // el origen, la pila en la posición del camello
        CamelStack jumpingCamels = camels.get(tile.position);
        camels.remove(tile.position); // ya no hay camellos en esa posición

        Integer newPosition = tile.ahead ? tile.position + 1 : tile.position - 1;
        jumpingCamels.setAllChildrenPosition(newPosition);

        // el destino
        CamelStack to = camels.get(newPosition);

        if (!camels.containsKey(newPosition) || to.isEmpty()) {
            // No hay nadie en esa posición, le asginamos la pila saltante
            camels.put(newPosition, jumpingCamels);
        } else {
            if (tile.ahead) {
                // Si es hacia delante - se mete encima de la pila actual
                to.addAll(jumpingCamels);
            } else {
                // Si es hacia atras - se mete por debajo de la pila actual
                jumpingCamels.addAll(to);
                camels.put(newPosition, jumpingCamels);
            }
        }
    }
    
    
    public void resetForNextRound() {
    	numUnmovedCamels = camelsCount;
    	resetHasMoved();
    }
    
    private void resetHasMoved() {
        for (CamelStack stack: camels.values()) {
            stack.resetHasMoved();
        }
    }

    private List<Camel> getUnmovedCamels() {
        List<Camel> unmoved = new ArrayList<>();
        for (CamelStack stack: camels.values()) {
            unmoved.addAll(stack.getUnmovedCamels());
        }

        return unmoved;
    }

    /**
     * Devuelve la lista de colores de camellos(identificador)
     * ordenados de ÚLTIMO a PRIMERO
     */
    public List<Camel> getOrderedCamelList() {
        List<Camel> standings = new ArrayList<>();
        for(CamelStack stack: camels.values()) {
            standings.addAll(stack);
        }

        return standings;
    }


    public Camel getWinner() {
        List<Camel> ordList = getOrderedCamelList();
    	return ordList.isEmpty() ? null : ordList.get(ordList.size() - 1);
    }

    public Camel getRunnerUp() {
        // Segundo puesto
        List<Camel> ordList = getOrderedCamelList();
        return ordList.isEmpty() ? null : ordList.get(ordList.size() - 2);
    }

    public Camel getLoser() {
        List<Camel> ordList = getOrderedCamelList();
        return ordList.isEmpty() ? null : ordList.get(0);
    }

    @Override
    public CamelsSnapshot getSnapshot() {
        CamelsSnapshot snapshot = new CamelsSnapshot();
        snapshot.camelsCount = camelsCount;
        snapshot.numUnmovedCamels = numUnmovedCamels;
        snapshot.camels = camels;

        return snapshot;
    }

    @Override
    public void setFromSnapshot(CamelsSnapshot snapshot) {
        camelsCount = snapshot.camelsCount;
        numUnmovedCamels = snapshot.numUnmovedCamels;
        camels = snapshot.camels;
    }

    /*public List<CamelColor> getListOfUnmovedColorCamels(){
    	List<CamelColor> listaColores = new ArrayList<>();
    	for(Camel c: getUnmovedCamels()) {
    		listaColores.add(c.color);
    	}
    	return listaColores;
    }*/
}
