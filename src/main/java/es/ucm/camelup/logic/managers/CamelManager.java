package es.ucm.camelup.logic.managers;

import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import es.ucm.camelup.logic.gameObjects.structures.CamelStack;
import es.ucm.camelup.logic.gameObjects.structures.CamelsContainer;
import es.ucm.camelup.logic.observers.StageObserver;

import java.util.*;

import static es.ucm.camelup.properties.GameProperties.*;

//f
public class CamelManager {
    /**
     * Clase encargada de gestionar las operaciones
     * directamente relacionadas con los camellos
     */
	private CamelsContainer camelsContainer;
	private Random random;
	private StageObserver stageObserver;

	public CamelManager(StageObserver stageObserver) {
		this.stageObserver = stageObserver;
		this.camelsContainer = new CamelsContainer();
		this.random = new Random();
		initialFill();
	}

	/**
	 * Relleno inicial (aleatorio)
	 */
	private void initialFill() {
		for (CamelColor col: DEFAULT_CAMELS) {
			camelsContainer.addCamel(new Camel(col, getRandomSteps()));
		}
	}

	/**
	 * Los camellos con sus posiciones y apilamientos
	 */
	public Map<Integer, CamelStack> getCamels() {
		return camelsContainer.getCamels();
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
    public void tirarDado() {
        Camel selectedCamel = camelsContainer.selectRandomUnmovedCamel();
		if (selectedCamel != null) {
			// Calcular la nueva posición del camello
			int newPosition = selectedCamel.getPosition() + getRandomSteps();

			//mover el camello
			camelsContainer.moveCamel(selectedCamel, newPosition);

			if (camelsContainer.getNumUnmovedCamels() == 0) {
				stageObserver.nextStage();
			}
		}
    }
}

