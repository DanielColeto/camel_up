package es.ucm.camelup.view;

import es.ucm.camelup.control.GameController;

import javax.swing.*;

public class BoardView extends JPanel {
    /**
     * Representa la vista del tablero
     */
    GameController gameController;
    public BoardView(GameController gameController) {
        this.gameController = gameController;
        init();
    }

    private void init() {
        this.add(new JLabel("En obras intensivas..."));
    }
}
