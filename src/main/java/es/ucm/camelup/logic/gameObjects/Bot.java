package es.ucm.camelup.logic.gameObjects;

import java.util.Random;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.enums.BotLevel;
import es.ucm.camelup.properties.GameProperties;

public class Bot extends Player{
	
	BotLevel level;
	public Bot(String alias, int order, BotLevel level) {
		super(alias, order);
		this.level = level;
	}
	
	public Integer selectAccion(Game game){
		Integer accion = null;
		if(this.level == BotLevel.EASY) {
			Random random = new Random();
    		accion = random.nextInt(4);
		}
		else if(this.level == BotLevel.MEDIUM) {
			accion = eleccionMedium(game);
		}
		else if(this.level == BotLevel.HARD) {
			accion = eleccionHard(game);
		}
		return accion;
	}

	
	private Integer eleccionMedium(Game game) {
		int numUnmovedCamels = game.getNumUnmovedCamels();
		//Integer turno = game.getTurno();
		//Integer num_jugadores = game.getPlayers().size();
		if(numUnmovedCamels <= 1) {
			return 1; //APOSTAR RONDA
		}
		else {
			return 0; //TIRAR
		}
	}
	
	private Integer eleccionHard(Game game) {
		int numUnmovedCamels = game.getNumUnmovedCamels();
		//Integer turno = game.getTurno();
		//Integer num_jugadores = game.getPlayers().size();
		if(numUnmovedCamels <= 1) {
			return 1; //APOSTAR RONDA
		}
		else {
			return 0; //TIRAR
		}
	}
}
