package es.ucm.camelup.logic.gameObjects;

import java.util.Random;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import utils.Pair;
import java.util.TreeMap;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.enums.BotLevel;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import es.ucm.camelup.logic.gameObjects.structures.CamelStack;
import es.ucm.camelup.properties.GameProperties;

public class Bot extends Player{
	private Random random;
	private BotLevel level;
	public Bot(String alias, int order, BotLevel level) {
		super(alias, order);
		this.level = level;
		this.random = new Random();
	}
	
	public Integer selectAccion(Game game){
		Integer accion = null;
		if(this.level == BotLevel.EASY) {
    		accion = random.nextInt(4);
		}
		else if(this.level == BotLevel.MEDIUM) {
			accion = eleccionAccionMedium(game);
		}
		else if(this.level == BotLevel.HARD) {
			accion = eleccionAccionHard(game);
		}
		return accion;
	}

	
	private Integer eleccionAccionMedium(Game game) {
		int numUnmovedCamels = game.getNumUnmovedCamels();
		//Integer turno = game.getTurno();
		//Integer num_jugadores = game.getPlayers().size();
		if(numUnmovedCamels <= 2) {
			return 1; //APOSTAR RONDA
		}
		else {
			return 0; //TIRAR
		}
	}
	
	private Integer eleccionAccionHard(Game game) {
		int numUnmovedCamels = game.getNumUnmovedCamels();
		//Integer turno = game.getTurno();
		//Integer num_jugadores = game.getPlayers().size();
		if(numUnmovedCamels <= 2) {
			return 1; //APOSTAR RONDA
		}
		else {
			return 0; //TIRAR
		}
	}
	
	
	private Integer camelColorAPos(CamelColor color) {
		List<CamelColor> default_camels_as_list = Arrays.asList(GameProperties.DEFAULT_CAMELS);
		return default_camels_as_list.indexOf(color);
	}
	
	//Dado un nivel de bot, toma una decisión si apuesta por ronda
	public Integer seleccionarRoundBet(Game game) {
		Integer pos_camello = null;
		if(this.level == BotLevel.EASY) {
			
			pos_camello = random.nextInt(5);
		}
		else if(this.level == BotLevel.MEDIUM) {
			//SELECCIONA ALEATORIAMENTE COMO CAMELLO GANADOR AL PRIMERO O SEGUNDO EN ESE MOMENTO
			//APOSTAR AL PRIMERO TIENE MAS PROBABILIDAD
			//LA LÓGICA SE PUEDE MODIFICAR
			List<Camel> lista_camellos = game.getOrderedCamelList();
			Integer camello_elegido;
			
			double probabilidadDeCero = 0.75;
			double aleatorio = random.nextDouble();
			if(aleatorio < probabilidadDeCero) {
				camello_elegido = 0;
			}
			else {
				camello_elegido = 1;
			}
			
			CamelColor colorCamello;
			if(camello_elegido == 0) {
				colorCamello = lista_camellos.get(lista_camellos.size() - 1).color;
			}
			else {
				colorCamello = lista_camellos.get(lista_camellos.size() - 2).color;
			}
			pos_camello = camelColorAPos(colorCamello);
		}
		else if(this.level == BotLevel.HARD) {
			List<Camel> lista_camellos = game.getOrderedCamelList();
			CamelColor color_camello_elegido;
			
			Camel primero = lista_camellos.get(lista_camellos.size() - 1);
			Camel segundo = lista_camellos.get(lista_camellos.size() - 2);
			Camel tercero = lista_camellos.get(lista_camellos.size() - 3);
			Camel cuarto = lista_camellos.get(lista_camellos.size() - 4);
			Camel quinto = lista_camellos.get(lista_camellos.size() - 5);
			/**/
			
			if(!primero.hasMoved) {
				if(!segundo.hasMoved) {
					double probabilidadDeCero = 0.75;
					double aleatorio = random.nextDouble();
					if(aleatorio < probabilidadDeCero) {
						color_camello_elegido = primero.color;
					}
					else {
						color_camello_elegido = segundo.color;
					}
					
				}
				else {
					color_camello_elegido = primero.color;
				}
			}
			else if(!segundo.hasMoved){
				color_camello_elegido = segundo.color;
			}
			else if(!tercero.hasMoved){
				 if(primero.getPosition() - tercero.getPosition() >3) {
					 
				 }
				
				
			}
			else {
				
			}
			
			
			//pos_camello = camelColorAPos(color_camello_elegido);
		}
		return pos_camello;
	}
	
	//Dado un nivel de bot, toma una decisión si apuesta por partida
	public Pair<Integer, Boolean> seleccionarGameBet(Game game) {
		Integer pos_camello = null; //Posición del camello en el botón
		Pair<Integer, Boolean> resultado = null;
		List<Camel> lista_camellos = game.getOrderedCamelList();
		
		if(this.level == BotLevel.EASY) {
			
		}
		else if(this.level == BotLevel.MEDIUM) {
			Integer seleccionApuesta = random.nextInt(2);
			if(seleccionApuesta == 0) {
				CamelColor colorCamello = lista_camellos.get(lista_camellos.size() - 1).color;
				pos_camello = camelColorAPos(colorCamello);
				resultado = new Pair<Integer,Boolean>(pos_camello, true);
			}
			else {
				CamelColor colorCamello = lista_camellos.get(0).color;
				pos_camello = camelColorAPos(colorCamello);
				resultado = new Pair<Integer,Boolean>(pos_camello, false);
			}
			//Apuesta por la victoria del primer camello.
		}
		else if(this.level == BotLevel.HARD) {
			
			
		}
		return resultado;
	}
	
	//Dado un nivel de bot, toma una decisión si pone una loseta
	public Pair<Integer, Boolean> seleccionarLoseta(Game game) {
		Pair<Integer,Boolean> sol = null;
		Integer accion = null;
		List<Camel> lista_camellos = game.getOrderedCamelList();
		if(this.level == BotLevel.EASY) {
			//EL BOT EASY NO PONE LOSETAS
		}
		else if(this.level == BotLevel.MEDIUM) {
			//EL BOT MEDIUM NO PONE LOSETAS
		}
		else if(this.level == BotLevel.HARD) {
			Integer pos_first_camel = lista_camellos.get(lista_camellos.size() - 1).getPosition();
			Integer pos_loseta = null;
			if(pos_first_camel < 15) {
				if(pos_first_camel + 2 <= 15) {
					pos_loseta = pos_first_camel + 2;
				}
				else {
					pos_loseta = pos_first_camel + 1;
				}
			}
			else {
				boolean ok = false;
				int i = 1;
				int j = 0;
				while(!ok && i <= 5) {
					if((lista_camellos.get(lista_camellos.size() - i).getPosition() - 
							lista_camellos.get(lista_camellos.size() - 1 - i).getPosition()) > 0) {
						pos_loseta = lista_camellos.get(lista_camellos.size() - 1).getPosition() - 1;
						ok = true;
					}
					else {
						i++;
					}
				}
				if(!ok) {
					pos_loseta = lista_camellos.get(0).getPosition() - 1;
				}
				
				
			}
			sol = new Pair<Integer,Boolean>(pos_loseta, false);
		}
		return sol;
	}
}
