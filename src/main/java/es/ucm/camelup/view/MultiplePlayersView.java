package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.Player;

import javax.swing.*;
import java.awt.*;

public class MultiplePlayersView extends JPanel {
	Integer numPlayers;
	//TurnoView turnoView;
	Game game;
	JPanel panelMomentaneo;
	public MultiplePlayersView(Integer numPlayers, Game game) {
		super(new BorderLayout());
		this.setBorder(BorderFactory.createMatteBorder(0,1,0,1, Color.black));
		this.numPlayers = numPlayers;
		this.game = game;
		init();
	}
	
	
	private void init() {
		//turnoView = new TurnoView(game);
		//this.add(turnoView, BorderLayout.NORTH);
		
		panelMomentaneo = new JPanel(new GridLayout(1, numPlayers));
		this.add(panelMomentaneo, BorderLayout.CENTER);
		repaintPlayers();
	};
	
	public void repaintAll() {
		//turnoView.pintarTurnoActual();
		repaintPlayers();
	}
	private void repaintPlayers() {
		panelMomentaneo.removeAll();
		for(Player c: game.getPlayers()){
			panelMomentaneo.add(new PlayerView(c, game.getCurrPlayer().equals(c)));
		}
	}
	
	/*public void removePanelTurno() {
		this.remove(turnoView);
	}*/
}
