package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.properties.GameProperties;
import es.ucm.camelup.view.dto.BetDto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ActionsView extends JPanel {
    /**
     * Representa la vista encargada de mostrar las acciones
     */
	Game game;
	GameView gameView;
	MultiplePlayersView multiplePlayersView;
	JPanel acciones;
    public ActionsView(Game game, GameView gameView) {
    	super(new BorderLayout());
		this.game = game;
		this.gameView = gameView;
        init();
    }

	public void repaintView() {
		// Repinta el tablero
		// vacio
		multiplePlayersView.repaintAll();
	}
    private void init() {
        this.setPreferredSize(new Dimension(500, 350));
        this.setBorder(BorderFactory.createLineBorder(Color.black));
		initPlayerView();
		anadirBotones();
    }

	private void initPlayerView() {
		this.multiplePlayersView = new MultiplePlayersView(GameProperties.DEF_PLAYER_COUNT, game);
		//repaintPlayer();
		this.add(multiplePlayersView, BorderLayout.CENTER);
		
	}

	public void repaintPlayer() {
		
		//playerView.pintarTurnoActual(game.getCurrPlayer());
	}
    
	public void anadirBotones() {
		acciones = new JPanel(new GridLayout(4,1));
		acciones.add(crearTirarDadoBtn());
		acciones.add(crearPonerLosetaBtn());
		acciones.add(crearApostarRondaBtn());
		acciones.add(crearApostarPartidaBtn());
		acciones.setBackground(new Color(250,235,190));
		acciones.setPreferredSize(new Dimension(400, 0));
		this.add(acciones,BorderLayout.WEST);	
	}
	
    private JButton crearTirarDadoBtn() {
		Icon icono = new ImageIcon("./imagenes/iconos/dado.png");
		JButton tirarDadoBtn = new JButton(icono);

		tirarDadoBtn.setToolTipText("Tirar dado");

		quitarFondoBtn(tirarDadoBtn);

		tirarDadoBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				game.rollDice();
				gameView.repaintViews();
			}
		});
		return tirarDadoBtn;
	}
    
    public JButton crearApostarRondaBtn() {
		Icon icono = new ImageIcon("./imagenes/iconos/apostar_ronda.gif");
		JButton apostarRonda = new JButton(icono);
		apostarRonda.setToolTipText("Apostar ronda");

		apostarRonda.setHorizontalTextPosition(JLabel.CENTER);
		apostarRonda.setVerticalTextPosition(JLabel.CENTER);
		
		apostarRonda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				BetDto bet = seleccionCamelloApuesta("APOSTAR RONDA");
				if (bet.color != null && bet.forWin != null) {
					boolean success = game.placeGameBet(bet.color, bet.forWin);
					if (!success) {
						showErrorDialog("<html>Ya ha apostado por este camello<br>en esta partida. Vuelva a apostar</html>");
					}
					gameView.repaintViews();
				}
			}
		});
    	quitarFondoBtn(apostarRonda);
    	
        return apostarRonda;
    }
    public JButton crearApostarPartidaBtn() {
		Icon icono = new ImageIcon("./imagenes/iconos/apostar_partida.png");
		JButton apostarPartida = new JButton(icono);
		apostarPartida.setToolTipText("Apostar partida");

		apostarPartida.setHorizontalTextPosition(JLabel.CENTER);
    	apostarPartida.setVerticalTextPosition(JLabel.CENTER);
		apostarPartida.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				BetDto bet = seleccionCamelloApuesta("APOSTAR PARTIDA");
				if (bet.color != null && bet.forWin != null) {
					boolean success = game.placeGameBet(bet.color, bet.forWin);
					if (!success) {
						showErrorDialog("<html>Ya ha apostado por este camello<br>en esta partida. Vuelva a apostar</html>");
					}
					gameView.repaintViews();
				}
			}
		});
    	quitarFondoBtn(apostarPartida);
    	
        return apostarPartida;
    }
    
    public JButton crearPonerLosetaBtn() {
		Icon icono = new ImageIcon("./imagenes/iconos/poner_loseta.gif");
		JButton ponerLoseta = new JButton(icono);
		ponerLoseta.setToolTipText("Poner loseta");

		ponerLoseta.setHorizontalTextPosition(JLabel.CENTER);
		ponerLoseta.setVerticalTextPosition(JLabel.CENTER);
		
		/*ponerLoseta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				BetDto bet = seleccionCamelloApuesta("APOSTAR RONDA");
				if (bet.color != null && bet.forWin != null) {
					boolean success = game.placeGameBet(bet.color, bet.forWin);
					if (!success) {
						showErrorDialog("<html>Ya ha apostado por este camello<br>en esta partida. Vuelva a apostar</html>");
					}
					gameView.repaintViews();
				}
			}
		});*/
    	quitarFondoBtn(ponerLoseta);
    	
        return ponerLoseta;
    }

    private BetDto seleccionCamelloApuesta(String texto) {
		CamelBetView d = new CamelBetView();
		BetDto result = d.showView(texto);
		return result;
	}

	private void showErrorDialog(String text) {
		JDialog d = new JDialog();
		d.setSize(300, 100);
		d.setLocationRelativeTo(null);
		JLabel label = new JLabel(text);
		label.setHorizontalAlignment(SwingConstants.CENTER);
		d.add(label);
		d.setModal(true);
		d.setTitle("ERROR");
		d.setVisible(true);
	}
    
    private void quitarFondoBtn(JButton btn) {
    	btn.setBorderPainted(false); 
    	btn.setContentAreaFilled(false); 
    	btn.setFocusPainted(false); 
    	btn.setOpaque(false);
    }
    
    
    public void changeToEndView(Camel winner, Camel loser) {
    	this.remove(acciones);
    	this.multiplePlayersView.removePanelTurno();
    	EndView endView = new EndView(winner, loser);
    	this.add(endView,BorderLayout.WEST);	
    }
    
    
}