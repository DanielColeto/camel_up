package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Player;

import javax.swing.*;

public class PlayerView extends JPanel {
    /**
     * Vista encargada de mostrar el jugador actual
     */
    JLabel playerAlias;
    Player player;
    public PlayerView(Player player) {
    	this.player = player;
        init();
    }
    private void init() {
        this.playerAlias = new JLabel();
        this.add(playerAlias);
        setPlayerAndPaint();
    }
    private void setPlayerAndPaint() {
        playerAlias.setText(player.getAlias() + ": " + player.getMoney() + " $");
    }
}
