package es.ucm.camelup.logic.managers;


import org.junit.Before;
import org.junit.Test;
import es.ucm.camelup.logic.gameObjects.Bot;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.enums.BotLevel;
import java.util.ArrayList;
import java.util.List;

import es.ucm.camelup.logic.managers.PlayerManager;
import static org.junit.Assert.assertEquals;

import org.junit.Before;


public class PlayerManagerTest {
	private List<Player> lista_jugadores;
	private PlayerManager playerManager;
	
	@Before
    public void setUp() {
        lista_jugadores = new ArrayList<>();
    }
	
	@Test
	public void pruebaBots_1() {
		Player jug_1 = new Player("Manolo", 0);
		lista_jugadores.add(jug_1);
		assertEquals(false, lista_jugadores.get(0).isBot());
	}
	@Test
	public void pruebaBots_2() {
		Player jug_2 = new Bot("Bot_1", 0,BotLevel.EASY);
		lista_jugadores.add(jug_2);
		assertEquals(true, lista_jugadores.get(0).isBot());
	}
	
	@Test
	public void pruebaBots_3() {
		Player jug_1 = new Player("Manolo", 0);
		Player jug_2 = new Bot("Bot_1", 0,BotLevel.EASY);
		lista_jugadores.add(jug_1);
		lista_jugadores.add(jug_2);
		assertEquals(false, lista_jugadores.get(0).isBot());
		assertEquals(true, lista_jugadores.get(1).isBot());
	}
}
