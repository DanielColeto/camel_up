package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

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
	PlayerView playerView;
    public ActionsView(Game game, GameView gameView) {
    	super(new BorderLayout());
		this.game = game;
		this.gameView = gameView;
        init();
    }

	public void repaintView() {
		// Repinta el tablero
		// vacio
		repaintPlayer();
	}
    private void init() {
    	
        this.setPreferredSize(new Dimension(500, 350));
        this.setBorder(BorderFactory.createLineBorder(Color.black));
		initPlayerView();
		anadirBotones();
    }

	private void initPlayerView() {
		this.playerView = new PlayerView();
		this.add(playerView, BorderLayout.CENTER);
		repaintPlayer();
	}

	public void repaintPlayer() {
		playerView.setPlayerAndPaint(game.getCurrPlayer());
	}
    
	public void anadirBotones() {
		JPanel acciones = new JPanel(new GridLayout(3,1));
		acciones.add(crearTirarDadoBtn());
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
    	JButton apostarRondaBtn = new JButton("Apostar por ronda");
    	
    	quitarFondoBtn(apostarRondaBtn);
    	
        return apostarRondaBtn;
    }
    public JButton crearApostarPartidaBtn() {
		Icon icono = new ImageIcon("./imagenes/iconos/apostar_partida.png");
		JButton apostarPartida = new JButton(icono);
		apostarPartida.setToolTipText("Apostar partida");

		apostarPartida.setHorizontalTextPosition(JLabel.CENTER);
    	apostarPartida.setVerticalTextPosition(JLabel.CENTER);
		apostarPartida.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				game.placeGameBet(CamelColor.BLUE);
				gameView.repaintViews();
			}
		});
    	quitarFondoBtn(apostarPartida);
    	
        return apostarPartida;
    }
    
    private void quitarFondoBtn(JButton btn) {
    	btn.setBorderPainted(false); 
    	btn.setContentAreaFilled(false); 
    	btn.setFocusPainted(false); 
    	btn.setOpaque(false);
    }
}
