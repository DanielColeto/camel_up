package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.events.Event;
import es.ucm.camelup.logic.events.EventListener;
import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.multiplayer.client.Cliente;
import es.ucm.camelup.multiplayer.events.PlayerExitedEvent;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.List;

import static es.ucm.camelup.view.DialogUtils.showDialog;

public class GameView extends JPanel implements EventListener {
    /**
     * Representa la vista del juego
     */

	
    private Game game;
	private MainView mainView;
    private BoardView boardView;
    private ActionsView actionsView;
    private ToolbarView toolbarView;

    public GameView(MainView mainView, List<Player> jugadores) {
        this(mainView, jugadores, null, null);
    }
	public GameView(MainView mainView, List<Player> jugadores, Cliente cliente, Long seed) {
		super(new BorderLayout());
		this.mainView = mainView;
		this.game = new Game(jugadores, this, seed, cliente);
		if (cliente != null)
			cliente.subscribe(this);
	}

	public void loadGame(String fileName) throws IOException {
		game.loadGame(fileName);
	}


    public void init() {
        addBoard();
        addActionsPane();
        addMenuBar();
    }
    
    public void checkBots() {
        game.checkBots();
    }

    private void addBoard() {
        this.boardView = new BoardView(game);
        this.add(boardView, BorderLayout.CENTER);
    }

    private void addMenuBar() {
        this.toolbarView = new ToolbarView(game, mainView);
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
        if(!game.isOnline() && !game.isGameEnded()) {
        	game.checkBots();
        }
    }
    
	private void showWinnerDialog() {
		//Lista de ganadores
		List<Player> winners = game.getWinner();
		
		//JDialog que sale al acabarse la partida
		JDialog d = new JDialog();
		d.setSize(500, 120);
		d.setLocationRelativeTo(null);
		//Panel que añadimos al JDialog para que sea más sencillo modificar las cosas con forma de rejilla 2,1.
		JPanel panelJdialog = new JPanel(new GridLayout(2,1));
		
		//Configuramos el texto de los ganadores.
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
		panelJdialog.add(label);
		/*
		//Boton que añadimos a la rejilla.
		JButton boton = new JButton("JUGAR DE NUEVO");
		boton.setSize(new Dimension(600,60));
		boton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				game.restartGame();
			}
		});
		panelJdialog.add(boton);
		*/
		//Añadimos el panel y especificaciones del JDialog.
		d.add(panelJdialog);
		d.setModal(false);
		d.setTitle("GAME STATS");
		d.setVisible(true);
		
		
	}


	public void botRollDice() {
		this.actionsView.botRollDice();
	}

	public void botApostarRonda() {
		this.actionsView.botApostarRonda();
	}
	public void botApostarPartida() {
		this.actionsView.botApostarPartida();
	}
	public void botPonerLoseta() {
		this.actionsView.botPonerLoseta();
	}

	@Override
	public void update(Event event) {
		if (event instanceof PlayerExitedEvent ev) {
			if (!game.getCliente().getNetworkIdentifier().equals(ev.playerId)) {
				game.getCliente().close();
				// unsubscribe para no recibir el mismo evento dos veces
				game.getCliente().unsubscribe(this);
				mainView.initFrame();
				String alias = ev.playerAlias == null ? "Un jugador" : ev.playerAlias;
				showDialog(alias + " se ha desconectado. La partida ha terminado.", "INFO");

			}
		}
	}
}
