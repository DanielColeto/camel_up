package es.ucm.camelup.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;

import static es.ucm.camelup.properties.GameProperties.FONT_FAMILY;
import static es.ucm.camelup.properties.GameProperties.GAME_TITLE;

public class WelcomeView extends JPanel {
    /**
     * La vista para la pantall de inicio(de bienvenida)
     * Permite empezar el juego
     */
    private MainView mainView;
    Color optionHoverColor = Color.ORANGE;
    Color optionNormalColor = Color.BLACK;

    public WelcomeView(MainView mainView) {
        super(new BorderLayout());
        this.mainView = mainView; // para mostrar el tablero despues de pulsar jugar
        init();
    }

    private void init() {
        // Añade las partes visuales de la ventana

        // Titulo
        JPanel titlePane = new JPanel(new BorderLayout());

        JLabel titleLabel = new JLabel(GAME_TITLE);
        titleLabel.setPreferredSize(new Dimension(500, 50));
        titleLabel.setFont(new Font(FONT_FAMILY, Font.PLAIN, 32));
        // Centramos
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titlePane.add(titleLabel, BorderLayout.SOUTH);

        JPanel buttonMenu = new JPanel(new GridLayout(3,1));

        buttonMenu.add(playOption());
        buttonMenu.add(loadOption());
        buttonMenu.add(settingsOption());

        this.add(titlePane, BorderLayout.NORTH);
        this.add(buttonMenu, BorderLayout.SOUTH);
    }

    private JLabel playOption() {
        JLabel lbl = new JLabel("PLAY");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                panelSelectNumeroDeJugadores();
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lbl.setForeground(optionHoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lbl.setForeground(optionNormalColor);
            }
        });

        return lbl;
    }

    private JLabel loadOption() {
        JLabel lbl = new JLabel("LOAD");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // acción al hacer click
                try {
                    mainView.loadGame();
                } catch (IOException ex) {
                    showDialog("No se han encontrado partidas guardadas", "ERROR");
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lbl.setForeground(optionHoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lbl.setForeground(optionNormalColor);
            }
        });

        return lbl;
    }

    private JLabel settingsOption() {
        JLabel lbl = new JLabel("SETTINGS");
        lbl.setForeground(optionNormalColor);
        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // acción al hacer click
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lbl.setForeground(optionHoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lbl.setForeground(optionNormalColor);
            }
        });

        return lbl;
    }
    
    private void panelSelectNumeroDeJugadores() {
    	this.removeAll();
    	this.setBorder(new EmptyBorder(10, 20, 20, 20));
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
        num_jugLabel.setBorder(new EmptyBorder(0, 0, 20, 0));
        num_jugLabel.setHorizontalAlignment(SwingConstants.CENTER);
		num_jugLabel.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
    	this.add(num_jugLabel, BorderLayout.NORTH);
    	
    	this.revalidate();
    	this.repaint();
    }

    private void showDialog(String text, String title) {
        JDialog d = new JDialog();
        d.setSize(300, 100);
        d.setLocationRelativeTo(null);
        JLabel label = new JLabel(text);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        d.add(label);
        d.setModal(true);
        d.setTitle(title);
        d.setVisible(true);
    }
}
