package es.ucm.camelup.logic.managers;

import es.ucm.camelup.logic.events.*;
import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.Tile;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import es.ucm.camelup.logic.gameObjects.structures.CamelStack;
import es.ucm.camelup.logic.gameObjects.structures.CamelsContainer;
import es.ucm.camelup.logic.snapshot.CamelsSnapshot;
import es.ucm.camelup.logic.snapshot.Snapshotable;
import es.ucm.camelup.properties.GameProperties;
import utils.Pair;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

import static es.ucm.camelup.properties.GameProperties.*;

public class CamelManager implements Snapshotable<CamelsSnapshot> {
    /**
     * Clase encargada de gestionar las operaciones
     * directamente relacionadas con los camellos
     */
	private CamelsContainer camelsContainer;
	private Random random;
	private TileManager tileManager;
	List<EventListener> observadores = new ArrayList<>();

	public CamelManager(TileManager tileManager, Long seed) {
		this.tileManager = tileManager;
		if (seed == null) {
			this.random = new Random();
		} else {
			this.random = new Random(seed);
		}
		this.camelsContainer = new CamelsContainer(random);
		initialFill();
	}

	public void subscribe(EventListener el) {
		if (!observadores.contains(el))
			observadores.add(el);
	}

	/*public void unsubscribe(EventListener el) {
		observadores.remove(el);
	}*/

	public void notifyObservers(Event ev) {
		for (EventListener el: observadores) {
			el.update(ev);
		}
	}

	/**
	 * Relleno inicial (aleatorio)
	 */
	private void initialFill() {
		for (CamelColor col: DEFAULT_CAMELS) {
			if (col == CamelColor.BLUE) {
				camelsContainer.addCamel(new Camel(col, 15));
			} else
				camelsContainer.addCamel(new Camel(col, 0));
		}
	}

	/**
	 * Los camellos con sus posiciones y apilamientos
	 */
	public Map<Integer, CamelStack> getCamels() {
		return camelsContainer.getCamels();
	}
	
	//NEW
	public List<Camel> getOrderedCamelList() {
		return camelsContainer.getOrderedCamelList();
	}
	

	/**
	 * @param position la posición del tablero a revisar
	 * @return true, si existe un camello en esta posición
	 */
	public boolean positionHasCamel(int position) {
		boolean result = true;
		CamelStack stack = camelsContainer.getCamels().get(position);
		if (stack == null || stack.isEmpty()) {
			result = false;
		}

		return result;
	}

	/**
	 * @return numero de pasos que se moverá el camello(aleatorio)
	 */
	private Integer getRandomSteps() {
		return random.nextInt(MAX_STEPS) + MIN_STEPS;
	}

	/**
	 * 	Tira dado
	 */
    public Pair<String, Integer> tirarDado() {
    	//Guardamos los resultados (color y número del dado) para mostrarlo por pantalla
    	Pair<String, Integer> pair = new Pair<String, Integer>("_", -1);
    	
        Camel selectedCamel = camelsContainer.selectRandomUnmovedCamel();
		if (selectedCamel != null) {
			int numeroDado = getRandomSteps();
			// Calcular la nueva posición del camello
			int newPosition = selectedCamel.getPosition() + numeroDado;
			
			pair.t = selectedCamel.color.name();
			pair.u = numeroDado;
			
			
			//Calcula la nueva posicion despues de caer en el Tile. Se podría cambiar para visualizar al camello yendo al tile y moviendose despues.
			//newPosition = posicionModificadaPorTile(newPosition);
			
			//mover el camello
			camelsContainer.moveCamel(selectedCamel, newPosition);

			Tile tile = tileManager.recibirRecompensa(newPosition);
			// si hay una loseta - saltar
			if (tile != null)
				camelsContainer.tileJump(tile);

			notifyObservers(new CamelMovedEvent(selectedCamel));//, newHeight));

			if (camelsContainer.getNumUnmovedCamels() == 0) {
				Camel winner = camelsContainer.getWinner();
				Camel runnerUp = camelsContainer.getRunnerUp();
				notifyObservers(new AllCamelsMovedEvent(winner, runnerUp));
				camelsContainer.resetForNextRound();
			}
			if(newPosition >= GameProperties.NUM_CELLS) {
				Camel winner = camelsContainer.getWinner();
				Camel runnerUp = camelsContainer.getRunnerUp();
				Camel loser = camelsContainer.getLoser();
				notifyObservers(new GameEndedEvent(winner, runnerUp, loser));
			}
		}
		return pair;
    }
    
    /*public List<CamelColor> getRemainingCamelColorsToMove(){
    	return camelsContainer.getListOfUnmovedColorCamels();
    }*/
    
    private int posicionModificadaPorTile(int posicion) {
    	Tile tile = tileManager.tileInPosition(posicion);
    	int posicionNueva = posicion;
    	int boolAentero;
    	if(tile != null) {
    		boolAentero = tile.ahead ? 1 : -1;
    		posicionNueva += boolAentero;
    	}
    	return posicionNueva;
    	
    }

	public CamelsSnapshot getSnapshot() {
		return camelsContainer.getSnapshot();
	}

	public void setFromSnapshot(CamelsSnapshot snapshot) {
		camelsContainer.setFromSnapshot(snapshot);
	}
    
	public int getNumUnmovedCamels() {
		return this.camelsContainer.getNumUnmovedCamels();
	}
	
}

