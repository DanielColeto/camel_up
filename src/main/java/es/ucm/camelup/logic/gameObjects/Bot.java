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
	private int contador_losetas;
	private int contador_apuestas_partida;
	private int contador_apuestas_ronda;
	private int currentStage;

	public Bot(String alias, int order, BotLevel level) {
		super(alias, order);
		this.level = level;
		this.random = new Random();
		this.contador_losetas = 0;
		this.contador_apuestas_partida = 0;
		this.contador_apuestas_ronda = 0;
		this.currentStage = 0;
	}
	
	public Integer selectAccion(Game game){
		Integer accion = null;
		
		if(game.getCurrentStage() > this.currentStage) { //Si hemos pasado de ronda, el bot puede colocar más losetas.
			this.currentStage = game.getCurrentStage();
			this.contador_losetas = 0;
			this.contador_apuestas_ronda = 0;
		}
		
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
		
		if(this.contador_apuestas_ronda < 2) {
			if(numUnmovedCamels <= 2) {
				this.contador_apuestas_ronda = this.contador_apuestas_ronda + 1;
				return 1; //APOSTAR RONDA
			}
			else {
				return 0; //TIRAR
			}
		}
		else {
			return 0; //TIRAR
		}
		
		
	}
	
	private Integer eleccionAccionHard(Game game) {
		
		Integer seleccion = null;
		int numUnmovedCamels = game.getNumUnmovedCamels();
		List<Camel> lista_camellos = game.getOrderedCamelList();
		if(lista_camellos.get(lista_camellos.size() - 1).getPosition() > 13) { //Si los camellos están a punto de llegar a meta
			if(this.contador_apuestas_partida < 3) {
				/*
				 * 
				 */
				double probabilidadDeCero = 0.70;
				double aleatorio = random.nextDouble();
				if(aleatorio < probabilidadDeCero) {
					this.contador_apuestas_partida = this.contador_apuestas_partida + 1;
					seleccion = 2; //Apuesta por partida
				}
				else {
					this.contador_apuestas_ronda = this.contador_apuestas_ronda + 1;
					seleccion = 1; //Apuesta por ronda
				}
				/*
				 * 
				 */
			}
			else {
				seleccion = 0; //Tirar dado
			}
			
				
		}
		else if(this.contador_losetas == 0) {
			/*
			*
			*
			*/
			
			
			if(this.contador_apuestas_ronda < 2) {
				if(lista_camellos.get(lista_camellos.size() - 1).getPosition() < 8){ //Si los camellos estan al principio del tablero
					if(numUnmovedCamels == 1) {
						double probabilidadDeCero = 0.85;
						double aleatorio = random.nextDouble();
						if(aleatorio < probabilidadDeCero) {
							this.contador_apuestas_ronda = this.contador_apuestas_ronda + 1;
							seleccion = 1; //Apuesta por ronda
						}
						else {
							seleccion = 0; //Tirar dado
						}
					}
					else if(numUnmovedCamels == 2) {
						double probabilidadDeCero = 0.60;
						double aleatorio = random.nextDouble();
						if(aleatorio < probabilidadDeCero) {
							this.contador_apuestas_ronda = this.contador_apuestas_ronda + 1;
							seleccion = 1; //Apuesta por ronda
						}
						else {
							seleccion = 0; //Tirar dado
						}
					}
					else {
						double probabilidadDeCero = 0.35;
						double aleatorio = random.nextDouble();
						if(aleatorio < probabilidadDeCero) {
							this.contador_losetas = this.contador_losetas + 1;
							seleccion = 3; //Poner loseta.
						}
						else {
							seleccion = 0; //Tirar dado
						}
					}
				}
				else {	//Si los camellos están por la mitad del tablero
					if(numUnmovedCamels <= 2) {
						this.contador_apuestas_ronda = this.contador_apuestas_ronda + 1;
						seleccion = 1; //Apuesta por ronda
					}
					else {
						double probabilidadDeCero = 0.70;
						double aleatorio = random.nextDouble();
						if(aleatorio < probabilidadDeCero) {
							seleccion = 0; //Tirar dado
						}
						else {
							this.contador_losetas = this.contador_losetas + 1;
							seleccion = 3; //Poner loseta.
						}
					}
				}
			}
			else {		
				double probabilidadDeCero = 0.70;
				double aleatorio = random.nextDouble();
				if(aleatorio < probabilidadDeCero) {
					seleccion = 0; //Tirar dado
				}
				else {
					this.contador_losetas = this.contador_losetas + 1;
					seleccion = 3; //Poner loseta.
				}				
			}
			
			
			/*
			*
			*
			*/
		}
		else { // Si el bot ya ha puesto su loseta esta ronda.
			
			/*
			*
			*
			*/
			
			
			if(this.contador_apuestas_ronda < 4) {
				if(lista_camellos.get(lista_camellos.size() - 1).getPosition() < 8){
					if(numUnmovedCamels == 1) {
						double probabilidadDeCero = 0.85;
						double aleatorio = random.nextDouble();
						if(aleatorio < probabilidadDeCero) {
							this.contador_apuestas_ronda = this.contador_apuestas_ronda + 1;
							seleccion = 1; //Apuesta por ronda
						}
						else {
							seleccion = 0; //Tirar dado
						}
					}
					else if(numUnmovedCamels == 2) {
						double probabilidadDeCero = 0.60;
						double aleatorio = random.nextDouble();
						if(aleatorio < probabilidadDeCero) {
							this.contador_apuestas_ronda = this.contador_apuestas_ronda + 1;
							seleccion = 1; //Apuesta por ronda
						}
						else {
							seleccion = 0; //Tirar dado
						}
					}
					else {
						seleccion = 0; //Tirar dado
					}
				}
				else {
					if(numUnmovedCamels <= 2) {
						this.contador_apuestas_ronda = this.contador_apuestas_ronda + 1;
						seleccion = 1; //Apuesta por ronda
					}
					else {
						seleccion = 0; //Tirar dado
					}
				}
				
				
			}
			else {		
				seleccion = 0; //Tirar dado		
			}
			
			/*
			 * 
			 * 
			 */
		}
		return seleccion;
	}
	
	
	private Integer camelColorAPos(CamelColor color) {
		List<CamelColor> default_camels_as_list = Arrays.asList(GameProperties.DEFAULT_CAMELS);
		return default_camels_as_list.indexOf(color);
	}
	
	/**************************************************************************************************
	 **************************************************************************************************
	 **************************************************************************************************
	 */
	
	//Dado un nivel de bot, toma una decisión si apuesta por ronda
	public Integer seleccionarRoundBet(Game game) {
		Integer pos_camello = null;
		if(this.level == BotLevel.EASY) {
			
			pos_camello = random.nextInt(5);
		}
		else if(this.level == BotLevel.MEDIUM) {
			//SELECCIONA ALEATORIAMENTE COMO CAMELLO GANADOR AL PRIMERO O SEGUNDO EN ESE MOMENTO
			//APOSTAR AL PRIMERO TIENE MAS PROBABILIDAD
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
			CamelColor color_camello_elegido = null;
			
			Camel primero = lista_camellos.get(lista_camellos.size() - 1);
			Camel segundo = lista_camellos.get(lista_camellos.size() - 2);
			Camel tercero = lista_camellos.get(lista_camellos.size() - 3);
			Camel cuarto = lista_camellos.get(lista_camellos.size() - 4);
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
				if( (primero.getPosition() - segundo.getPosition()) < 3) {
					color_camello_elegido = segundo.color;
				}
				else {
					color_camello_elegido = primero.color;
				}
			}
			else if(!tercero.hasMoved){
				 if(primero.getPosition() - tercero.getPosition() > 3) {
					 color_camello_elegido = primero.color;
				 }
				 else {
					 color_camello_elegido = tercero.color;
				 }
			}
			else {
				if(primero.getPosition() - cuarto.getPosition() > 3) {
					color_camello_elegido = primero.color;
				}
				else {
					color_camello_elegido = cuarto.color;
				}
			}
			
			
			pos_camello = camelColorAPos(color_camello_elegido);
		}
		return pos_camello;
	}
	
	//Dado un nivel de bot, toma una decisión si apuesta por partida
	public Pair<Integer, Boolean> seleccionarGameBet(Game game) {
		Integer pos_camello = null; //Posición del camello en el botón
		Pair<Integer, Boolean> resultado = null;
		List<Camel> lista_camellos = game.getOrderedCamelList();
		
		if(this.level == BotLevel.EASY) {
			pos_camello = random.nextInt(5);
			boolean direccion = random.nextBoolean();
			resultado = new Pair<Integer,Boolean>(pos_camello, direccion);
		}
		else if(this.level == BotLevel.MEDIUM) {
			//BOT MEDIUM NO APUESTA POR PARTIDA
		}
		else if(this.level == BotLevel.HARD) {
			//APUESTA O AL GANADOR EN ESE MOMENTO O AL PERDEDOR EN ESE MOMENTO	
			
			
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
		}
		return resultado;
	}
	
	//Dado un nivel de bot, toma una decisión si pone una loseta
	public Pair<Integer, Boolean> seleccionarLoseta(Game game) {
		Pair<Integer,Boolean> sol = null;
		Integer pos_loseta = null;
		List<Camel> lista_camellos = game.getOrderedCamelList();
		if(this.level == BotLevel.EASY) {
			pos_loseta = random.nextInt(16);
			boolean direccion = random.nextBoolean();
			sol = new Pair<Integer,Boolean>(pos_loseta, direccion);
		}
		else if(this.level == BotLevel.MEDIUM) {
			//EL BOT MEDIUM NO PONE LOSETAS
		}
		else if(this.level == BotLevel.HARD) {
			Integer pos_first_camel = lista_camellos.get(lista_camellos.size() - 1).getPosition();
			
			if(pos_first_camel < 15) {
				if(pos_first_camel + 2 <= 15 && game.tileInPosition(pos_first_camel + 2) == null) {
					pos_loseta = pos_first_camel + 2;
				}
				else if(game.tileInPosition(pos_first_camel + 1) == null){
					pos_loseta = pos_first_camel + 1;
				}
			}
			else {
				boolean ok = false;
				int i = 1;
				int j = 0;
				while(!ok && i <= 5) {
					if((lista_camellos.get(lista_camellos.size() - i).getPosition() - 
							lista_camellos.get(lista_camellos.size() - 1 - i).getPosition()) > 0
							&& game.tileInPosition(lista_camellos.get(lista_camellos.size() - 1).getPosition() - 1) == null) {
						
						pos_loseta = lista_camellos.get(lista_camellos.size() - 1).getPosition() - 1;
						ok = true;
					}
					else {
						i++;
					}
				}
				if(!ok && game.tileInPosition(lista_camellos.get(0).getPosition() - 1) == null) {
					pos_loseta = lista_camellos.get(0).getPosition() - 1;
				}
				
				
			}
			if(pos_loseta == null) {
				this.contador_losetas = this.contador_losetas + 1;
				pos_loseta = pos_first_camel + 2;
			}
			sol = new Pair<Integer,Boolean>(pos_loseta, false);
		}
		return sol;
	}
}
