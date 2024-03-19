package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Player;

import javax.swing.*;

public class PlayerView extends JPanel {
    /**
     * Vista encargada de mostrar el jugador actual
     */
    JLabel playerAlias;
    public PlayerView() {
        init();
    }
    private void init() {
        this.playerAlias = new JLabel();
        this.add(playerAlias);
    }
    public void setPlayerAndPaint(Player player) {
        playerAlias.setText(player.getAlias() + ": " + player.getMoney() + " $");
    }
}
