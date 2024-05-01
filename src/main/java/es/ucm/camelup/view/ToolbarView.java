package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.net.URI;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static es.ucm.camelup.properties.GameProperties.SAVE_FORMAT;
import static es.ucm.camelup.view.DialogUtils.showDialog;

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
        this.setBackground(new Color(251,176,92));
        JButton settings = new JButton("Ajustes");
        settings.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	SettingsView settingsView = new SettingsView(game, mainView);
            }
        });
        this.add(settings);
       
    }

    public void disableSave() {
        saveGame.hide();
    }
}
