package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Bot;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.enums.BotLevel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static es.ucm.camelup.properties.GameProperties.FONT_FAMILY;
import static es.ucm.camelup.properties.GameProperties.GAME_TITLE;

public class WelcomeView extends JPanel {
    /**
     * La vista para la pantall de inicio(de bienvenida)
     * Permite empezar el juego
     */
    private MainView mainView;
    Color optionHoverColor = Color.ORANGE;
    Color optionNormalColor = Color.BLACK;

    public WelcomeView(MainView mainView) {
        super(new BorderLayout());
        this.mainView = mainView; // para mostrar el tablero despues de pulsar jugar
        init();
    }

    private void init() {
        this.setPreferredSize(new Dimension(500, 250));
        // Añade las partes visuales de la ventana

        // Titulo

        JLabel titleLabel = new JLabel(GAME_TITLE);
        titleLabel.setPreferredSize(new Dimension(500, 50));
        titleLabel.setFont(new Font(FONT_FAMILY, Font.PLAIN, 32));
        // Centramos
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel buttonMenu = new JPanel(new GridLayout(4,1));
        buttonMenu.add(titleLabel);
        buttonMenu.add(playOption());
        buttonMenu.add(loadOption());
        buttonMenu.add(settingsOption());

        this.add(buttonMenu, BorderLayout.CENTER);
    }

    private JLabel playOption() {
        JLabel lbl = new JLabel("PLAY");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
            	showOnlineOrLocalView();
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lbl.setForeground(optionHoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lbl.setForeground(optionNormalColor);
            }
        });

        return lbl;
    }

    private JLabel loadOption() {
        JLabel lbl = new JLabel("LOAD");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // acción al hacer click
                showLoadView();
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lbl.setForeground(optionHoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lbl.setForeground(optionNormalColor);
            }
        });

        return lbl;
    }

    private void showOnlineOrLocalView() {
        this.removeAll();
        this.setBorder(new EmptyBorder(20, 40, 5, 50));
        this.add(new OnlineOrLocalView(this.mainView));


        this.revalidate();
        this.repaint();
    }
    
    private void showLoadView() {
        this.removeAll();
        this.setBorder(new EmptyBorder(20, 40, 5, 50));
        this.add(new LoadGameView(this));


        this.revalidate();
        this.repaint();
    }

    public void returnToBaseView() {
        this.removeAll();
        init();

        this.revalidate();
        this.repaint();
    }

    public void loadSelectedGame(String fileName) {
        try {
            mainView.loadGame(fileName);
        } catch (IOException ex) {
            showDialog("Error al cargar la partida " + fileName, "ERROR");
        }
    }

    private JLabel settingsOption() {
        JLabel lbl = new JLabel("SETTINGS");
        lbl.setForeground(optionNormalColor);
        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // acción al hacer click
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lbl.setForeground(optionHoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lbl.setForeground(optionNormalColor);
            }
        });

        return lbl;
    }
    
    private void showDialog(String text, String title) {
        JDialog d = new JDialog();
        d.setSize(300, 100);
        d.setLocationRelativeTo(null);
        JLabel label = new JLabel(text);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        d.add(label);
        d.setModal(true);
        d.setTitle(title);
        d.setVisible(true);
    }
}
