package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;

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
        this.setBackground(new Color(250,235,190));
		initPlayerView();
        crearTirarDadoBtn();
        crearApostarRondaBtn();
        crearApostarPartidaBtn();
    }

	private void initPlayerView() {
		this.playerView = new PlayerView();
		this.add(playerView);
		repaintPlayer();
	}

	public void repaintPlayer() {
		playerView.setPlayerAndPaint(game.getCurrPlayer());
	}
    
    public void crearTirarDadoBtn() {
    	Icon icono = new ImageIcon("./imagenes/iconos/dado.png");
    	JButton tirarDadoBtn = new JButton("Tirar dado",icono);
    	
    	tirarDadoBtn.setHorizontalTextPosition(JLabel.CENTER);
    	tirarDadoBtn.setVerticalTextPosition(JLabel.CENTER);
    	
    	tirarDadoBtn.setBorderPainted(false); 
    	tirarDadoBtn.setContentAreaFilled(false); 
    	tirarDadoBtn.setFocusPainted(false); 
    	tirarDadoBtn.setOpaque(false);
		tirarDadoBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				gameView.repaintViews();
			}
		});
        this.add(tirarDadoBtn);
    }
    public void crearApostarRondaBtn() {
    	JButton apostarRondaBtn = new JButton("Apostar por ronda");
    	apostarRondaBtn.setHorizontalTextPosition(JLabel.CENTER);
    	apostarRondaBtn.setVerticalTextPosition(JLabel.CENTER);
    	
    	apostarRondaBtn.setBorderPainted(false); 
    	apostarRondaBtn.setContentAreaFilled(false); 
    	apostarRondaBtn.setFocusPainted(false); 
    	apostarRondaBtn.setOpaque(false);
        this.add(apostarRondaBtn);
    }
    public void crearApostarPartidaBtn() {
    	JButton apostarPartida = new JButton("Tirar dado");
    	apostarPartida.setHorizontalTextPosition(JLabel.CENTER);
    	apostarPartida.setVerticalTextPosition(JLabel.CENTER);
    	
    	apostarPartida.setBorderPainted(false); 
    	apostarPartida.setContentAreaFilled(false); 
    	apostarPartida.setFocusPainted(false); 
    	apostarPartida.setOpaque(false);
        this.add(apostarPartida);
    }
}
