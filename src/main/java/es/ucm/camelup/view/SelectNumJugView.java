package es.ucm.camelup.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static es.ucm.camelup.properties.GameProperties.DARK_ORANGE;
import static es.ucm.camelup.properties.GameProperties.FONT_FAMILY;

/**
 * Vista para que el usuario elija el numero de jugadores
 */
public class SelectNumJugView extends JPanel{
    private MainView mainView;
    private WelcomeView welcomeView;
    public SelectNumJugView(MainView mainView, WelcomeView welcomeView) {
        super(new BorderLayout());
        this.setBackground(DARK_ORANGE);
        this.mainView = mainView;
        this.welcomeView = welcomeView;
        init();
    }

    private void init() {
        JPanel selectPlayers = new JPanel(new GridLayout(1,4,10,10));
        for(Integer i = 2; i <=5; i++) {
            JButton boton = new JButton(String.valueOf(i));
            boton.setFont(new Font("Serif", Font.BOLD, 30));
            boton.setForeground(Color.BLUE);
            selectPlayers.add(boton);
            Integer num_jugadores = i;
            boton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    welcomeView.toNextCard(new TiposDeJugadoresView(mainView, num_jugadores));
                }
            });
        }

        selectPlayers.setBackground(DARK_ORANGE);
        this.add(selectPlayers,BorderLayout.CENTER);

        JLabel num_jugLabel = new JLabel("NÚMERO DE JUGADORES");
        num_jugLabel.setForeground(Color.black);
        num_jugLabel.setBackground(DARK_ORANGE);
        num_jugLabel.setBorder(new EmptyBorder(0, 0, 20, 0));
        num_jugLabel.setHorizontalAlignment(SwingConstants.CENTER);
        num_jugLabel.setFont(new Font(FONT_FAMILY, Font.BOLD, 20));
        this.add(num_jugLabel, BorderLayout.NORTH);
    }
}
