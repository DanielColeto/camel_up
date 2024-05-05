package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static es.ucm.camelup.properties.GameProperties.DARK_ORANGE;

public class ToolbarView extends JPanel {
    /**
     * Represental la vista del menu superior
     */
    Game game;
    MainView mainView;
    JButton saveGame;
    public ToolbarView(Game game, MainView mainView) {
        super(new FlowLayout(FlowLayout.LEFT));
        this.mainView = mainView;
        this.game = game;
        init();
    }
    public void repaintView() {
        // Repinta el tablero
        // vacio
    }

    private void init() {
        this.setBorder(BorderFactory.createLineBorder(Color.black));
        this.setBackground(DARK_ORANGE);
        JButton settings = new JButton("Ajustes");
        settings.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	SettingsView settingsView = new SettingsView(game, mainView, false);
            }
        });
        this.add(settings);
       
    }
}
