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
        JButton rulesBtn = new JButton("Reglas");
        rulesBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Desktop.getDesktop().browse(URI.create("https://github.com/UCM-FDI-DISIA/project-camelup_gp/wiki/Reglas-Originales"));
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        JButton exitBtn = new JButton("Salir");
        exitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Salimos del juego
                System.exit(0);
            }
        });
        this.add(rulesBtn);
        this.add(exitBtn);
        
        JButton restartGame = new JButton("Reiniciar partida");
        restartGame.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	mainView.initFrame();
            }
        });
        this.add(restartGame);

        saveGame = new JButton("Guardar partida");
        saveGame.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    game.saveGame(LocalDateTime.now().format(DateTimeFormatter.ofPattern(SAVE_FORMAT)) + ".json");
                    showDialog("La partida se ha guardado correctamente", "INFO");
                } catch (IOException ex) {
                    showDialog(ex.getMessage(), "ERROR");
                }

            }
        });
        if (!game.isOnline()) // no se puede guardar una partida online
            this.add(saveGame);
    }

    public void disableSave() {
        saveGame.hide();
    }
}
