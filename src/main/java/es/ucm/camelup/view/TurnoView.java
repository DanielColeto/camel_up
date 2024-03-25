package es.ucm.camelup.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.Player;

public class TurnoView extends JPanel {
	    
		/**
	     * Vista encargada de mostrar a los jugadores
	     */
	    JLabel playerAlias;
	    JLabel turnoLabel;
	    Game game;
	    public TurnoView(Game game) {
	    	this.game = game;
	        init();
	    }
	    
	    private void init() {
	    	this.setPreferredSize(new Dimension(50, 50));
	        this.playerAlias = new JLabel();
	        this.turnoLabel = new JLabel();
	        this.add(turnoLabel);
	        this.add(playerAlias);
	        pintarTurnoActual();
	    }
	    

	    public void pintarTurnoActual() {
	    	Player player = game.getCurrPlayer();
	        turnoLabel.setText("TURNO");
	        turnoLabel.setForeground(Color.BLACK);
	        
	        playerAlias.setText(player.getAlias());
	        playerAlias.setForeground(Color.RED);  
	        //Se puede cambiar el tamaño al gusto y la fuente
	        playerAlias.setFont(new Font(turnoLabel.getFont().getName(), turnoLabel.getFont().getStyle(),12));
	    }
}

