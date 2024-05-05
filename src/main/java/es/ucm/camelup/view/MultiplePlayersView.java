package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.Player;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MultiplePlayersView extends JPanel {
	Integer numPlayers;
	//TurnoView turnoView;
	Game game;
	JPanel panelMomentaneo;
	List<PlayerView> listaJugadores;

	public MultiplePlayersView(Integer numPlayers, Game game) {
		super(new BorderLayout());
		this.setBorder(BorderFactory.createMatteBorder(0,1,0,1, Color.black));
		this.numPlayers = numPlayers;
		this.game = game;
		this.listaJugadores = new ArrayList<>();
		init();
	}
	
	
	private void init() {
		//turnoView = new TurnoView(game);
		//this.add(turnoView, BorderLayout.NORTH);
		
		panelMomentaneo = new JPanel(new GridLayout(1, numPlayers));
		this.add(panelMomentaneo, BorderLayout.CENTER);
		fillPlayers();
	};
	
	public void repaintAll() {
		//turnoView.pintarTurnoActual();
		repaintPlayers();
	}

	private void fillPlayers() {
		for(Player c: game.getPlayers()){
			PlayerView pv = new PlayerView(c, game.getCurrPlayer().equals(c));
			panelMomentaneo.add(pv);
			listaJugadores.add(pv);
		}
	}
	private void repaintPlayers() {
		// actualiza la vista de jugadores
		//panelMomentaneo.removeAll();
		int i = 0;
		for(Player c: game.getPlayers()){
			// Si el juego ha acabado, no marcamos el dueño del turno actual
			boolean isCurrent = game.getCurrPlayer().equals(c);
			boolean isWinner = false;
			if (game.isGameEnded()) {
				isCurrent = false;
				isWinner = game.getWinner().contains(c);
			}
			listaJugadores.get(i).updateView(c, isCurrent, isWinner);
			i++;
		}
	}
	
	/*public void removePanelTurno() {
		this.remove(turnoView);
	}*/
}
