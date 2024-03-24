package es.ucm.camelup.view;

import static es.ucm.camelup.properties.GameProperties.DEF_PLAYER_COUNT;
import static es.ucm.camelup.properties.GameProperties.FONT_FAMILY;
import static es.ucm.camelup.properties.GameProperties.GAME_TITLE;
import static es.ucm.camelup.properties.GameProperties.NUM_CELLS_PAGE;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.JLayeredPane;

import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.properties.GameProperties;

public class EndView extends JPanel{
	private Camel winner;
	private Camel loser;
	
	public EndView(Camel winner, Camel loser) {
		super(new BorderLayout());
		this.winner = winner;
		this.loser = loser;
		init();
	}
	
	private void init() {
		this.setBackground(new Color(250,235,190));

        this.setPreferredSize(new Dimension(500, 350));
        this.setBorder(BorderFactory.createLineBorder(Color.black));

        JLayeredPane panel = new JLayeredPane();
    	panel.setBackground(new Color(250, 250, 0)); 
    	
        CamelView camel = new CamelView(winner,0,true);
        CamelView camelLoser = new CamelView(loser,0,false);
        panel.add(camel, 1);
        panel.add(camelLoser,2);
                
        //panel.add(new JButton("GANADOR ENCONTRADO"),3);
        //panel.add(new JLabel("Winner"));
    	this.add(panel, BorderLayout.CENTER);		
    }
}
