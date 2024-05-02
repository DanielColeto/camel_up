package es.ucm.camelup.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static es.ucm.camelup.properties.GameProperties.*;
import static es.ucm.camelup.view.DialogUtils.showConfirmDialog;
import static es.ucm.camelup.view.DialogUtils.showDialog;

public class LoadGameView extends JPanel {
    private WelcomeView welcomeView;
    public LoadGameView(WelcomeView welcomeView) {
        super(new BorderLayout());
        this.welcomeView = welcomeView;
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
        for (int i = 0; i < MAX_SAVED; i++) {
            JPanel panel = new JPanel(new BorderLayout());
            panel.setBackground(DARK_ORANGE);
            JButton slot = new JButton();
            panel.add(slot, BorderLayout.CENTER);
            String title = "SLOT " + (i + 1);
            String slotInfo = "VACIO";
            slot.setEnabled(false); // no se puede hacer click
            if (i < fileNames.size()) {
                slot.setEnabled(true); // SE puede hacer click
                slotInfo = fileNames.get(i).format(DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy"));
                String savedFile = fileNames.get(i).format(DateTimeFormatter.ofPattern(SAVE_FORMAT)) + ".json";
                slot.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        welcomeView.loadSelectedGame(savedFile);
                    }
                });

                String imagePath = "/imagenes/auxiliares/modificacion/trash.png";
                ImageIcon icono = new ImageIcon(getClass().getResource(imagePath));
                Image image = icono.getImage(); // transform it
                Image newimg = image.getScaledInstance(25, 25,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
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
            }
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
                welcomeView.returnToBaseView();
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

        fileNames.sort(Collections.reverseOrder());

        return fileNames;
    }

    private void deleteFileAndReloadView(String fileName) {
        File myObj = new File(SAVE_DIR + fileName);
        if (myObj.delete()) {
            this.removeAll();
            addSavedGames();
            addButtons();
            this.revalidate();
            this.repaint();
        } else {
            showDialog("Ha ocurrido un error al intentar eliminar partida", "ERROR");
        }
    }
}
