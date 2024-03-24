package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.Camel;

import javax.swing.*;
import java.awt.*;

public class GameView extends JPanel {
    /**
     * Representa la vista del juego
     */

	
    private Game game;
    private BoardView boardView;
    private ActionsView actionsView;
    private ToolbarView toolbarView;
    private EndView endView;

    public GameView(Integer nPlayers, MainView mainView) {
        super(new BorderLayout());
        this.game = new Game(nPlayers, this);
        init();
    }

    private void init() {
        addBoard();
        addActionsPane();
        addMenuBar();
    }

    private void addBoard() {
        this.boardView = new BoardView(game, this);
        this.add(boardView, BorderLayout.CENTER);
    }

    private void addMenuBar() {
        this.toolbarView = new ToolbarView(this);
        this.add(toolbarView, BorderLayout.NORTH);
    }

    private void addActionsPane() {
        this.actionsView = new ActionsView(game, this);
        this.add(actionsView, BorderLayout.SOUTH);
    }
    
    public void addEndPane(Camel winner, Camel loser) {
    	if(actionsView != null) {
    		this.remove(actionsView);
    	}
    	this.endView = new EndView(winner, loser);
    	this.add(endView, BorderLayout.SOUTH);
    }

    public void repaintViews() {
        // Actualizar las vistas conforme el estado actual
        boardView.repaintView();
        actionsView.repaintView();
        toolbarView.repaintView();
    }
    
}
