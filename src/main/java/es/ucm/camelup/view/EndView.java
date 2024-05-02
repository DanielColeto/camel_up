package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Camel;

import javax.swing.*;
import java.awt.*;

import static es.ucm.camelup.properties.GameProperties.LIGHT_ORANGE;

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
		this.setBackground(LIGHT_ORANGE);

        this.setPreferredSize(new Dimension(300, 300));
        this.setBorder(BorderFactory.createLineBorder(Color.black));

        JLayeredPane panel = new JLayeredPane();
    	panel.setBackground(new Color(250, 250, 0)); 
    	
        CamelView camel = new CamelView(winner,0,true);
        CamelView camelLoser = new CamelView(loser,0,false);
        panel.add(camel, 1);
        panel.add(camelLoser,2);

		JLabel labelWin = new JLabel(new ImageIcon(getClass().getResource("/imagenes/auxiliares/endgame/trophee.png")));
		labelWin.setBounds(50, 120, 48,48);
		panel.add(labelWin, 2);
		JLabel labelLose = new JLabel(new ImageIcon(getClass().getResource("/imagenes/auxiliares/endgame/last-medal.png")));
		labelLose.setBounds(190, 110, 60,60);
		panel.add(labelLose, 2);

		//panel.add(new JButton("GANADOR ENCONTRADO"),3);
        //panel.add(new JLabel("Winner"));
    	this.add(panel, BorderLayout.CENTER);		
    }
}
