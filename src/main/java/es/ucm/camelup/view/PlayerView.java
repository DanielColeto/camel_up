package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Player;

import javax.swing.*;
import java.awt.*;

public class PlayerView extends JPanel {
    /**
     * Vista encargada de mostrar el jugador actual
     */
    JLabel playerAlias;
    Player player;
    public PlayerView(Player player) {
        super(new GridLayout(2,1));
    	this.player = player;
        init();
    }
    private void init() {
        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        //Icon icono = new ImageIcon(getClass().getResource("/imagenes/jugadores/arab_avatar.png"));
        String imagePath = "/imagenes/jugadores/" + player.getAlias() + ".png";
        Icon icono = new ImageIcon(getClass().getResource(imagePath));
        JLabel avatar = new JLabel(icono);
        avatar.setPreferredSize(new Dimension(50, 150));
        this.add(avatar);

        this.playerAlias = new JLabel("", SwingConstants.CENTER);
        this.add(playerAlias);
        setPlayerAndPaint();
    }
    private void setPlayerAndPaint() {
        playerAlias.setText(player.getAlias() + ": " + player.getMoney() + " $");
        playerAlias.setHorizontalTextPosition(SwingConstants.CENTER);
    }
}
