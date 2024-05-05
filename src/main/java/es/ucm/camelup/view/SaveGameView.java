package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static es.ucm.camelup.properties.GameProperties.*;
import static es.ucm.camelup.view.DialogUtils.showConfirmDialog;
import static es.ucm.camelup.view.DialogUtils.showDialog;

public class SaveGameView extends JPanel {
    private SettingsView settingsView;
    private Game game;
    public SaveGameView(SettingsView settingsView, Game game) {
        super(new BorderLayout());
        this.game = game;
        this.settingsView = settingsView;
        addSavedGames();
        addButtons();
    }

    private void addSavedGames() {
        JPanel container = new JPanel(new GridLayout(MAX_SAVED,1));
        container.setBackground(DARK_ORANGE);
        fillContainer(container);
        this.add(container, BorderLayout.CENTER);
    }

    private void fillContainer(JPanel container) {
        List<LocalDateTime> fileNames = getSavedFiles();
        boolean first = true;
        for (int i = 0; i < MAX_SAVED; i++) {
            JPanel panel = new JPanel(new BorderLayout());
            panel.setBackground(DARK_ORANGE);
            JButton slot = new JButton();
            panel.add(slot, BorderLayout.CENTER);
            String title = "SLOT " + (i + 1);
            String slotInfo = "VACIO";
            slot.setEnabled(false); // no se puede hacer click
            if (i < fileNames.size()) {
                slotInfo = fileNames.get(i).format(DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy"));
                String savedFile = fileNames.get(i).format(DateTimeFormatter.ofPattern(SAVE_FORMAT)) + ".json";

                String imagePath = "/imagenes/auxiliares/modificacion/trash.png";
                ImageIcon icono = new ImageIcon(getClass().getResource(imagePath));
                Image image = icono.getImage(); // transform it
                Image newimg = image.getScaledInstance(25, 25,  Image.SCALE_SMOOTH); // scale it the smooth way
                icono = new ImageIcon(newimg);  // transform it back

                JButton avatar = new JButton(icono);
                avatar.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        if (showConfirmDialog("Quiere eliminar esta partida?", "INFO")) {
                        deleteFileAndReloadView(savedFile);
                        }
                    }
                });
                panel.add(avatar, BorderLayout.EAST);
            } else if (first) {
                first = false;
                slot.setEnabled(true);
            }
            slot.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {
                        game.saveGame(LocalDateTime.now().format(DateTimeFormatter.ofPattern(SAVE_FORMAT)) + ".json");
                        reloadView();
                    } catch (IOException ex) {
                        showDialog(ex.getMessage(), "ERROR");
                    }
                }
            });

            slot.setText(title + " - " + slotInfo);
            slot.setFont(new Font(FONT_FAMILY, Font.PLAIN, 16));

            container.add(panel);
        }
    }

    private void addButtons() {
        JButton cancel = new JButton("VOLVER");
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(DARK_ORANGE);
        bar.add(cancel, BorderLayout.WEST);
        cancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                settingsView.setButtonsList();
            }
        });
        this.add(bar, BorderLayout.SOUTH);
    }

    private List<LocalDateTime> getSavedFiles() {
        File dir = new File(SAVE_DIR);
        File[] directoryListing = dir.listFiles();
        List<LocalDateTime> fileNames = new ArrayList<>();
        if (directoryListing != null) {
            for (File child : directoryListing) {
                try {
                    // Quitamos la extensión final
                    fileNames.add(LocalDateTime.parse(child.getName().replace(".json", ""), DateTimeFormatter.ofPattern(SAVE_FORMAT)));
                } catch (DateTimeParseException dt) {}
            }
        }

        Collections.sort(fileNames);

        return fileNames;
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
