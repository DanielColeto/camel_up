package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Player;

import javax.swing.*;
import java.awt.*;

import static es.ucm.camelup.properties.GameProperties.FONT_FAMILY;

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
        String imagePath = "/imagenes/jugadores/Jugador " + player.getOrder() + ".png";
        ImageIcon icono = new ImageIcon(getClass().getResource(imagePath));
        Image image = icono.getImage(); // transform it
        Image newimg = image.getScaledInstance(100, 100,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
        icono = new ImageIcon(newimg);  // transform it back

        JLabel avatar = new JLabel(icono);
        this.add(avatar);

        this.playerAlias = new JLabel("", SwingConstants.CENTER);
        this.add(playerAlias);
        setPlayerAndPaint();
    }
    private void setPlayerAndPaint() {
        playerAlias.setText(player.getAlias() + ": $" + player.getMoney());
        playerAlias.setFont(new Font(FONT_FAMILY, Font.PLAIN, 24));
        playerAlias.setHorizontalTextPosition(SwingConstants.CENTER);
    }
}
