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
    private static String mensajeBienvenida = "Bienvenido a\n" + GAME_TITLE;

    public WelcomeView(MainView mainView) {
        super(new BorderLayout());
        this.mainView = mainView; // para mostrar el tablero despues de pulsar jugar
        init();
    }

    private void init() {
        // Añade las partes visuales de la ventana

        // Titulo
        JLabel welcomeLabel = new JLabel(mensajeBienvenida);
        welcomeLabel.setPreferredSize(new Dimension(500, 100));
        welcomeLabel.setFont(new Font(FONT_FAMILY, Font.PLAIN, 32));
        // Centramos titulo
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel buttonMenu = new JPanel();
        JButton play = new JButton("JUGAR");
        play.setPreferredSize(new Dimension(100, 50));
        play.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Inicia el juego
                mainView.initGame(DEF_PLAYER_COUNT);
            }
        });
        buttonMenu.add(play);

        this.add(welcomeLabel, BorderLayout.NORTH);
        this.add(buttonMenu, BorderLayout.SOUTH);
    }
}
