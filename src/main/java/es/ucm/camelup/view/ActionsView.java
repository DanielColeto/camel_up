package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import es.ucm.camelup.logic.events.Event;
import es.ucm.camelup.logic.events.EventListener;
import es.ucm.camelup.logic.exceptions.TileException;
import es.ucm.camelup.logic.gameObjects.Bet;
import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.Tile;
import es.ucm.camelup.multiplayer.events.ClientActionEvent;
import es.ucm.camelup.multiplayer.events.PutTileEvent;
import es.ucm.camelup.multiplayer.events.RoundBetEvent;
import es.ucm.camelup.multiplayer.events.RollDiceEvent;
import es.ucm.camelup.multiplayer.events.GameBetEvent;
import es.ucm.camelup.properties.GameProperties;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import static es.ucm.camelup.properties.GameProperties.DARK_ORANGE;
import static es.ucm.camelup.properties.GameProperties.LIGHT_ORANGE;

public class ActionsView extends JPanel implements EventListener {
    /**
     * Representa la vista encargada de mostrar las acciones
     */
	private Game game;
	private GameView gameView;
	private MultiplePlayersView multiplePlayersView;
	private JPanel acciones;

	
	private List<JButton> listaBotones = new ArrayList<>();
	//private List<JButton> listaCompApRonda = new ArrayList<>();
	//private List<JButton> listaCompApPartida = new ArrayList<>();
	//private List<JButton> listaCompLoseta = new ArrayList<>();
	
    public ActionsView(Game game, GameView gameView) {
    	super(new BorderLayout());
		this.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
		this.game = game;
		this.gameView = gameView;
		if(game.isOnline()){
			game.getCliente().subscribe(this);
		}
        init();
    }

	public void repaintView() {
		// Repinta el tablero
		// vacio
		multiplePlayersView.repaintAll();
		checkClientHasTurn();
	}

	private void checkClientHasTurn() {
		if (game.isOnline() && !game.isGameEnded()) {
			if (game.getCurrPlayer().getNetworkIdentifier().equals(game.getCliente().getNetworkIdentifier())) {
				for (JButton btn : listaBotones) {
					btn.setEnabled(true);
				}
			} else {
				for (JButton btn : listaBotones) {
					btn.setEnabled(false);
				}
			}
		}
	}

    private void init() {
        this.setPreferredSize(new Dimension(500, 200));
		this.add(new JPanel(), BorderLayout.CENTER);
		initPlayerView();
		anadirBotones();

		if (game.isOnline() && !game.isGameEnded()) {
			anadirChat();
		}
    }

	private void initPlayerView() {
		this.multiplePlayersView = new MultiplePlayersView(GameProperties.DEF_PLAYER_COUNT, game);
		//repaintPlayer();
		this.add(multiplePlayersView, BorderLayout.EAST);
	}

	private void anadirChat() {
		ChatPlayerView chatView = new ChatPlayerView(game.getCliente());
		chatView.setBackground(DARK_ORANGE);
		this.add(chatView, BorderLayout.CENTER);
	}
	public void repaintPlayer() {
		
		//playerView.pintarTurnoActual(game.getCurrPlayer());
	}
    
	public void anadirBotones() {
		listaBotones.clear();
		acciones = new JPanel(new GridLayout(2,2));
		acciones.setBorder(BorderFactory.createMatteBorder(0,0,0,1,Color.black));
		acciones.add(crearTirarDadoBtn());
		acciones.add(crearPonerLosetaBtn());
		acciones.add(crearApostarRondaBtn());
		acciones.add(crearApostarPartidaBtn());
		acciones.setBackground(LIGHT_ORANGE);
		acciones.setPreferredSize(new Dimension(170, 0));
		this.add(acciones,BorderLayout.WEST);
		checkClientHasTurn();
	}
	
    private JButton crearTirarDadoBtn() {
		Icon icono = new ImageIcon(getClass().getResource("/imagenes/iconos/dado.png"));
		JButton tirarDadoBtn = new JButton(icono);

		tirarDadoBtn.setToolTipText("Tirar dado");
		
		listaBotones.add(tirarDadoBtn);
		
		quitarFondoBtn(tirarDadoBtn);

		tirarDadoBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				rollDiceAnimation();		
			}
		});
		
		return tirarDadoBtn;
	}
    
    public JButton crearApostarRondaBtn() {
		Icon icono = new ImageIcon(getClass().getResource("/imagenes/iconos/apuesta ronda.png"));
		JButton apostarRonda = new JButton(icono);
		apostarRonda.setToolTipText("Apostar ronda");

		apostarRonda.setHorizontalTextPosition(JLabel.CENTER);
		apostarRonda.setVerticalTextPosition(JLabel.CENTER);
		
		listaBotones.add(apostarRonda);
		
		apostarRonda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Bet bet = seleccionCamelloApuesta("APOSTAR RONDA", false);
				if (bet != null) {
					boolean success = game.placeRoundBet(bet);
					if (!success) {
						showErrorDialog("<html>Se ha superado el límite de apuestas por este camello.<br>Vuelva a apostar.</html>");
					}
					gameView.repaintViews();
				}
			}
		});
    	quitarFondoBtn(apostarRonda);
    	
        return apostarRonda;
    }
    public JButton crearApostarPartidaBtn() {
		Icon icono = new ImageIcon(getClass().getResource("/imagenes/iconos/apuesta partida.png"));
		JButton apostarPartida = new JButton(icono);
		apostarPartida.setToolTipText("Apostar partida");

		apostarPartida.setHorizontalTextPosition(JLabel.CENTER);
    	apostarPartida.setVerticalTextPosition(JLabel.CENTER);
    	
    	listaBotones.add(apostarPartida);
    	
		apostarPartida.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Bet bet = seleccionCamelloApuesta("APOSTAR PARTIDA", true);
				if (bet != null) {
					boolean success = game.placeGameBet(bet);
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
		Icon icono = new ImageIcon(getClass().getResource("/imagenes/iconos/poner loseta.png"));
		JButton ponerLoseta = new JButton(icono);
		ponerLoseta.setToolTipText("Poner loseta");

		ponerLoseta.setHorizontalTextPosition(JLabel.CENTER);
		ponerLoseta.setVerticalTextPosition(JLabel.CENTER);

		quitarFondoBtn(ponerLoseta);
		
		listaBotones.add(ponerLoseta);
		
		ponerLoseta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Tile tile = seleccionLoseta();
				if (tile != null) {
					try {
						game.addTile(tile);
						
					} catch(TileException te) {
						showErrorDialog(te.getMessage());
					}
					gameView.repaintViews();
				}
			}
		});
    	
        return ponerLoseta;
    }

    private Bet seleccionCamelloApuesta(String texto, boolean isGameBet) {
		CamelBetView d = new CamelBetView(game, game.getCurrPlayer());
		Bet bet = d.showView(texto, isGameBet);
		if (bet.camelColor == null || (isGameBet && bet.forWin == null)) {
			bet = null;
		}

		return bet;
	}

	private Tile seleccionLoseta() {
		PutTileView tileView = new PutTileView(game, game.getCurrPlayer());
		Tile tile = tileView.showView();
		if (tile.position == null || tile.ahead == null) {
			tile = null;
		}

		return tile;
	}
	
	private Tile seleccionLoseta(Integer position, boolean ahead) {
		Tile tile = new Tile();
		tile.ahead = ahead;
		tile.position = position;
		
		return tile;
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
		
		
		
		Timer swingTimer = new Timer(2000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                
            	d.dispose();
            	
                // Detén el temporizador si no necesitas más ejecuciones repetidas
                ((Timer) e.getSource()).stop();
            }
        });

        if(game.getCurrPlayer().isBot()){
        	swingTimer.start();
        }
        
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
    	//this.multiplePlayersView.removePanelTurno();
    	EndView endView = new EndView(winner, loser);
    	this.add(endView,BorderLayout.WEST);	
    }

	public void devolverBotones() {
		gameView.repaintViews();
		if (!game.isGameEnded()) { // si no ha acabado, volver a pintar los botones de accion
			this.remove(acciones);
			anadirBotones();
			this.revalidate();
			this.repaint();
		}
	}
    
    
    public void botRollDice() {
    	JButton botonRoll = this.listaBotones.get(0);
    	  Timer swingTimer = new Timer(100, new ActionListener() {
              @Override
              public void actionPerformed(ActionEvent e) {
            	  botonRoll.doClick();
                  // Detén el temporizador si no necesitas más ejecuciones repetidas
                  ((Timer) e.getSource()).stop();
              }
          });
    	  swingTimer.start();

    	
    }
    
    public void botApostarRonda() {
    	JButton botonApRonda = this.listaBotones.get(2);
    	botonApRonda.doClick();
    }
    public void botApostarPartida() {
    	JButton botonApPartida = this.listaBotones.get(3);
    	botonApPartida.doClick();
    }
    
    public void botPonerLoseta() {
    	JButton botonPonerLoseta = this.listaBotones.get(1);
    	botonPonerLoseta.doClick();
    }


	private void rollDiceAnimation() {
		this.remove(acciones);
		acciones = new RollDiceView(game, this);
		this.add(acciones,BorderLayout.WEST);
	}
    private void multiplayerPutTileUpdate(Integer position, boolean ahead) {
    	Tile tile = seleccionLoseta(position, ahead);
    	try {
			game.addTile(tile);
			
		} catch(TileException te) {
			showErrorDialog(te.getMessage());
		}
    	gameView.repaintViews();
    }
    
    public void multiplayerRoundBetUpdate(String playerId, CamelColor camelColor) {
    	Bet bet = new Bet();
    	bet.playerId = playerId;
    	bet.camelColor = camelColor;
    	
		game.placeRoundBet(bet);
		this.repaintView();
	}
    
    public void multiplayerGameBetUpdate(String playerId, CamelColor camelColor, boolean forWin) {
    	Bet bet = new Bet();
    	bet.playerId = playerId;
    	bet.camelColor = camelColor;
    	bet.forWin = forWin;
    	
		game.placeGameBet(bet);
		this.repaintView();
	}

	@Override
	public void update(Event event) {
		if (event instanceof ClientActionEvent ev) {
			if (ev.playerId.equals(game.getCurrPlayer().getPlayerId())) {
				if (ev instanceof RollDiceEvent) {
					rollDiceAnimation();
				}
				else if(ev instanceof PutTileEvent) {
					PutTileEvent putTileEvent = (PutTileEvent) ev;
					multiplayerPutTileUpdate(putTileEvent.getCasilla(), putTileEvent.isAhead());
				} 
				else if(ev instanceof RoundBetEvent) {
					RoundBetEvent roundBetEvent = (RoundBetEvent) ev;
					multiplayerRoundBetUpdate(roundBetEvent.playerId, roundBetEvent.getCamelColor());
				} 
				else if(ev instanceof GameBetEvent) {
					GameBetEvent gameBetEvent = (GameBetEvent) ev;
					multiplayerGameBetUpdate(gameBetEvent.playerId, gameBetEvent.getCamelColor(), gameBetEvent.isForWin());
				}
				
			}
		}
	}
}