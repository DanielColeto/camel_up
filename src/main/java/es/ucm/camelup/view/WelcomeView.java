package es.ucm.camelup.view;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static es.ucm.camelup.properties.GameProperties.*;

public class WelcomeView extends JPanel {
    /**
     * La vista para la pantall de inicio(de bienvenida)
     * Permite empezar el juego
     */
    private MainView mainView;
    private static String mensajeBienvenida = "Bienvenido a";

    public WelcomeView(MainView mainView) {
        super(new BorderLayout());
        this.mainView = mainView; // para mostrar el tablero despues de pulsar jugar
        init();
    }

    private void init() {
        // Añade las partes visuales de la ventana

        // Titulo
        JPanel titlePane = new JPanel(new BorderLayout());

        JLabel welcomeLabel = new JLabel(mensajeBienvenida);
        JLabel titleLabel = new JLabel(GAME_TITLE);
        welcomeLabel.setPreferredSize(new Dimension(500, 50));
        titleLabel.setPreferredSize(new Dimension(500, 50));
        welcomeLabel.setFont(new Font(FONT_FAMILY, Font.PLAIN, 32));
        titleLabel.setFont(new Font(FONT_FAMILY, Font.PLAIN, 32));
        // Centramos
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titlePane.add(welcomeLabel, BorderLayout.NORTH);
        titlePane.add(titleLabel, BorderLayout.SOUTH);

        JPanel buttonMenu = new JPanel();
        JButton play = new JButton("JUGAR");
        play.setFont(new Font(FONT_FAMILY, Font.PLAIN, 10));
        play.setPreferredSize(new Dimension(100, 50));
        play.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	panelSelectNumeroDeJugadores();
            }
        });
        buttonMenu.add(play);

        this.add(titlePane, BorderLayout.NORTH);
        this.add(buttonMenu, BorderLayout.SOUTH);
    }
    
    private void panelSelectNumeroDeJugadores() {
    	this.removeAll();
    	
    	JPanel selectPlayers = new JPanel(new GridLayout(2,2,10,10));
    	for(Integer i = 2; i <=5; i++) {
    		JButton boton = new JButton(i + " JUGADORES");
    		boton.setForeground(Color.BLUE);
    		selectPlayers.add(boton);
    		Integer num_jugadores = i;
    		boton.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					mainView.initGame(num_jugadores);
				}
    		});
    	}
    	this.add(selectPlayers,BorderLayout.CENTER);
    	JLabel num_jugLabel = new JLabel("ELECCIÓN NÚMERO DE JUGADORES");
    	num_jugLabel.setForeground(Color.MAGENTA);
		num_jugLabel.setHorizontalAlignment(SwingConstants.CENTER);
		num_jugLabel.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
    	this.add(num_jugLabel, BorderLayout.NORTH);
    	
    	this.revalidate();
    	this.repaint();
    }
}
