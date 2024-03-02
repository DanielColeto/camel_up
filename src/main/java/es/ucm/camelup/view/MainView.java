package es.ucm.camelup.view;

import es.ucm.camelup.control.GameController;

import javax.swing.*;
import java.awt.*;

import static es.ucm.camelup.properties.GameProperties.GAME_ALIAS;

public class MainView extends JFrame {
    /**
     * La vista principal que controla las otras vistas
      */
    private GameController gameController;

    public MainView(){
        super(GAME_ALIAS);
        this.gameController = new GameController();
        initFrame();
    }

    private void initFrame() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setView(new WelcomeView(this), false);

        // Mostramos la vista
        this.setVisible(true);
    }

    public void initGame(Integer nPlayers) {
        // Mostramos el tablero
        gameController.initGame(nPlayers);
        setView(new BoardView(gameController), true);
    }

    private void setView(Container pane, Boolean fullScreen) {
        // Cambia de vista ajustando la ventana a ella
        this.setContentPane(pane);

        if (fullScreen) {
            // Pantalla completa
            this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        } else {
            // Ajusta tamaño al contenido
            this.pack();
            // Centramos la pantalla
            centerFrame();
        }
        // Volvemos a pintar, si lo quitamos, se queda igual la vista
        this.revalidate();
        this.repaint();
    }

    private void centerFrame() {
        // Mueve la ventana al centro de la pantalla
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        this.setLocation(dim.width/2-this.getWidth()/2, dim.height/2-this.getHeight()/2);
    }
}
