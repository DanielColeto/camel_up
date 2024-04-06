package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class GameView extends JPanel {
    /**
     * Representa la vista del juego
     */

	
    private Game game;
    private BoardView boardView;
    private ActionsView actionsView;
    private ToolbarView toolbarView;

    public GameView(Integer nPlayers) {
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
        this.boardView = new BoardView(game);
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
    		actionsView.changeToEndView(winner, loser);
    		//PONER UNA VENTANA EMERGENTE QUE PONGA EL GANADOR DE LA PARTIDA??
    		this.showWinnerDialog();
    	}
    }

    public void repaintViews() {
        // Actualizar las vistas conforme el estado actual
        boardView.repaintView();
        actionsView.repaintView();
        toolbarView.repaintView();
    }
    
	private void showWinnerDialog() {
		List<Player> winners = game.getWinner();
		JDialog d = new JDialog();
		d.setSize(300, 100);
		d.setLocationRelativeTo(null);
		JLabel label = new JLabel();
		if(winners.size() == 1) {
			label.setText("GANADOR: " + winners.get(0).getAlias());
		}
		else {
			label.setText("GANADORES: ");
			String ganadores = "";
			int i = 0;
			for(Player p: winners) {
				if(i == 0) {
					ganadores +=  p.getAlias();
					i++;
				}
				else {
					ganadores += ", " + p.getAlias();
				}
				
			}
			label.setText(label.getText() + ganadores);
		}
		label.setHorizontalAlignment(SwingConstants.CENTER);
		d.add(label);
		d.setModal(false);
		d.setTitle("GAME STATS");
		d.setVisible(true);
	}
}
