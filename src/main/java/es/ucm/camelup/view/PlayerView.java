package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Player;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static es.ucm.camelup.properties.GameProperties.*;

public class PlayerView extends JPanel {
    /**
     * Vista encargada de mostrar el jugador actual
     */
    JLabel playerAlias;
    JLabel playerMoney;
    Player player;
    Integer currMoney;
    boolean isCurrent;
    JLabel avatar;
    public PlayerView(Player player, boolean isCurrent) {
        super(new GridLayout(3,1));
    	this.player = player;
        this.currMoney = player.getMoney();
        this.isCurrent = isCurrent;
        init();
    }
    private void init() {
        this.setBorder(BorderFactory.createMatteBorder(0,0,0,1, Color.black));
        if (isCurrent) { // si el jugador tiene turno - colorearlo de otra forma
            this.setBackground(Color.orange);
        } else {
            this.setBackground(LIGHT_ORANGE);
        }
        //Icon icono = new ImageIcon(getClass().getResource("/imagenes/jugadores/arab_avatar.png"));
        String imagePath = "/imagenes/jugadores/Jugador " + player.getOrder() + ".png";
        ImageIcon icono = new ImageIcon(getClass().getResource(imagePath));
        Image image = icono.getImage(); // transform it
        Image newimg = image.getScaledInstance(100, 100,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
        icono = new ImageIcon(newimg);  // transform it back

        avatar = new JLabel(icono);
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
        playerMoney = new JLabel("$" + currMoney, SwingConstants.CENTER);
        playerMoney.setFont(new Font(FONT_FAMILY, Font.PLAIN, 26));
        return playerMoney;
    }

    /**
     * Actualiza la vista
     * @param player - el jugador con los cambios
     * @param isCurrent - si el jugador tiene el turno
     */
    public void updateView(Player player, boolean isCurrent, boolean isWinner) {
        this.player = player;
        this.isCurrent = isCurrent;

        if (isCurrent) {
            this.setBackground(Color.orange);
        } else {
            this.setBackground(LIGHT_ORANGE);
        }
        this.revalidate();
        this.repaint();

        // animación dinero
        if (currMoney != player.getMoney()) {
            if (currMoney < player.getMoney()) {
                playerMoney.setForeground(new Color(118,194,124)); // fuente verde si ha ganado dinero
            } else {
                playerMoney.setForeground(new Color(236,88,65)); // fuente roja si ha perdido dinero
            }

            // Timer para animar la de/incrementacion de los numeros

            Timer timer = new Timer(100, null);
            timer.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // decrementar/incrementar hasta llegar al saldo actual
                    if (currMoney < player.getMoney()) {
                        currMoney++;
                    } else {
                        currMoney--;
                    }
                    playerMoney.setText("$" + currMoney);
                    playerMoney.revalidate();
                    playerMoney.repaint();
                    if (currMoney == player.getMoney())
                        timer.stop();
                }
            });

            timer.setRepeats(true);
            timer.start();
        } else { // si no ha cambiado mantenemos en fuente negra
            playerMoney.setForeground(Color.black);
        }

        if (isWinner) {
            setWinnerWithTimer();
        }
    }

    int numIter;
    private void setWinnerWithTimer() {
        Timer timer = new Timer(100, null);
        numIter = 0;
        timer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String imagePath = "/imagenes/jugadores/Jugador " + player.getOrder() + ".png";
                Color skyBlue = new Color(225, 246, 255);
                if (numIter % 2 == 0) {
                    setBackground(LIGHT_ORANGE);
                } else {
                    setBackground(skyBlue);
                    // añadimos corona
                    imagePath = "/imagenes/jugadores/Jugador " + player.getOrder() + "_corona.png";
                }
                numIter++;
                if (numIter >= 10) {
                    setBackground(skyBlue);
                    // añadimos corona
                    imagePath = "/imagenes/jugadores/Jugador " + player.getOrder() + "_corona.png";
                    timer.stop();
                }
                ImageIcon icono = new ImageIcon(getClass().getResource(imagePath));
                Image image = icono.getImage(); // transform it
                Image newimg = image.getScaledInstance(100, 100,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
                icono = new ImageIcon(newimg);  // transform it back
                avatar.setIcon(icono);
                revalidate();
                repaint();
            }
        });
        timer.start();
    }
}
