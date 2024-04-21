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
    boolean isCurrent;
    public PlayerView(Player player, boolean isCurrent) {
        super(new GridLayout(3,1));
    	this.player = player;
        this.isCurrent = isCurrent;
        init();
    }
    private void init() {
        this.setBorder(BorderFactory.createMatteBorder(0,0,0,1, Color.black));
        if (isCurrent) { // si el jugador tiene turno - colorearlo de otra forma
            this.setBackground(Color.orange);
        }
        //Icon icono = new ImageIcon(getClass().getResource("/imagenes/jugadores/arab_avatar.png"));
        String imagePath = "/imagenes/jugadores/Jugador " + player.getOrder() + ".png";
        ImageIcon icono = new ImageIcon(getClass().getResource(imagePath));
        Image image = icono.getImage(); // transform it
        Image newimg = image.getScaledInstance(100, 100,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
        icono = new ImageIcon(newimg);  // transform it back

        JLabel avatar = new JLabel(icono);
        this.add(avatar);


        this.add(getPlayerAlias());
        this.add(getPlayerMoney());
    }
    private JLabel getPlayerAlias() {
        this.playerAlias = new JLabel(player.getAlias(), SwingConstants.CENTER);
        playerAlias.setFont(new Font(FONT_FAMILY, Font.PLAIN, 20));
        return playerAlias;
    }

    private JLabel getPlayerMoney() {
        JLabel playerMoney = new JLabel("$" + player.getMoney(), SwingConstants.CENTER);
        playerMoney.setFont(new Font(FONT_FAMILY, Font.PLAIN, 20));
        return playerMoney;
    }
}
