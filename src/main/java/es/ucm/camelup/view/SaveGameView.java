package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.snapshot.GameSnapshot;
import es.ucm.camelup.logic.snapshot.SaveLoadManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.time.Instant;
import java.util.List;

import static es.ucm.camelup.properties.GameProperties.*;
import static es.ucm.camelup.view.DialogUtils.*;

public class SaveGameView extends JPanel {
    private SettingsView settingsView;
    private Game game;
    public SaveGameView(SettingsView settingsView, Game game) {
        super(new BorderLayout());
        this.setOpaque(false);
        this.game = game;
        this.settingsView = settingsView;
        addSavedGames();
        addButtons();
    }

    private void addSavedGames() {
        JPanel container = new JPanel(new GridLayout(MAX_SAVED,1));
        container.setOpaque(false);
        fillContainer(container);
        this.add(container, BorderLayout.CENTER);
    }

    private void fillContainer(JPanel container) {
        List<GameSnapshot> games = SaveLoadManager.getSavedFiles();
        boolean first = true;
        for (int i = 0; i < MAX_SAVED; i++) {
            JPanel panel;
            if (i < games.size()) {
                GameSnapshot game = games.get(i);
                Instant instant = Instant.ofEpochSecond(game.timestamp);
                String savedFile = SAVE_FORMATTER.format(instant) + ".json";
                panel = new SavedGameView(false, game.gameAlias, instant);
                ((SavedGameView) panel).deleteBtn.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        if (showConfirmDialog("Quiere eliminar esta partida?", "INFO")) {
                            deleteFileAndReloadView(savedFile);
                        }
                    }
                });

                ((SavedGameView) panel).editBtn.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        game.gameAlias = showInputDialog("Introduzca el nuevo nombre", "Cambiar nombre", game.gameAlias);
                        try {
                            SaveLoadManager.saveGame(game, savedFile);
                            reloadView();
                        } catch (IOException ignored) {
                            showDialog("Error al guardar el archivo", "ERROR");
                        }
                    }
                });
            } else {
                panel = new JPanel(new BorderLayout());
                panel.setOpaque(false);
                JButton slot = new JButton();
                panel.add(slot, BorderLayout.CENTER);
                if (first) {
                    first = false;
                    slot.setEnabled(true);
                } else {
                    slot.setEnabled(false); // no se puede hacer click
                }
                slot.setText("VACIO");
                slot.setFont(new Font(FONT_FAMILY, Font.PLAIN, 16));
                slot.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        try {
                            game.saveGame("Juego de " + game.getCurrPlayer().getAlias());
                            reloadView();
                        } catch (IOException ex) {
                            showDialog(ex.getMessage(), "ERROR");
                        }
                    }
                });
            }


            container.add(panel);
        }
    }

    private void addButtons() {
        JButton cancel = new JButton("VOLVER");
        JPanel bar = new JPanel(new BorderLayout());
        bar.setOpaque(false);
        bar.add(cancel, BorderLayout.WEST);
        cancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                settingsView.setButtonsList();
            }
        });
        this.add(bar, BorderLayout.SOUTH);
    }

    private void deleteFileAndReloadView(String fileName) {
        File myObj = new File(SAVE_DIR + fileName);
        if (myObj.delete()) {
            reloadView();
        } else {
            showDialog("Ha ocurrido un error al intentar eliminar partida", "ERROR");
        }
    }
    private void reloadView() {
        this.removeAll();
        addSavedGames();
        addButtons();
        this.revalidate();
        this.repaint();
    }
}
