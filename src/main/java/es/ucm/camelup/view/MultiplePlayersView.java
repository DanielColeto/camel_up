package es.ucm.camelup.view;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JPanel;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.Player;

public class MultiplePlayersView extends JPanel {
	Integer numPlayers;
	TurnoView turnoView;
	Game game;
	JPanel panelMomentaneo;
	public MultiplePlayersView(Integer numPlayers, Game game) {
		super(new BorderLayout());
		this.numPlayers = numPlayers;
		this.game = game;
		init();
	}
	
	
	private void init() {
		turnoView = new TurnoView(game);
		this.add(turnoView, BorderLayout.NORTH);
		
		panelMomentaneo = new JPanel(new GridLayout(numPlayers,1));
		this.add(panelMomentaneo, BorderLayout.CENTER);
		repaintPlayers();
	};
	
	public void repaintAll() {
		turnoView.pintarTurnoActual();
		repaintPlayers();
	}
	private void repaintPlayers() {
		panelMomentaneo.removeAll();
		for(Player c: game.getPlayers()){
			panelMomentaneo.add(new PlayerView(c));
		}
	}
	
	public void removePanelTurno() {
		this.remove(turnoView);
	}
}
