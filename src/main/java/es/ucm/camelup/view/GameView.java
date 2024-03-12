package es.ucm.camelup.view;

import es.ucm.camelup.control.GameController;

import javax.swing.*;
import java.awt.*;

public class GameView extends JPanel {
    /**
     * Representa la vista del juego
     */
    private Game game;

    public GameView(Integer nPlayers) {
        super(new BorderLayout());
        this.game = new Game(nPlayers);
        init();
    }

    private void init() {
        addBoard();
        addActionsPane();
        addMenuBar();
    }

    private void addBoard() {
        this.add(new BoardView(), BorderLayout.CENTER);
    }

    private void addMenuBar() {
        this.add(new ToolbarView(), BorderLayout.NORTH);
    }

    private void addActionsPane() {
        this.add(new ActionsView(), BorderLayout.SOUTH);
    }
}
