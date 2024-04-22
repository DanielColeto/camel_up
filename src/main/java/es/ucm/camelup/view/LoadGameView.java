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
        fillContainer(container);
        this.add(container, BorderLayout.CENTER);
    }

    private void fillContainer(JPanel container) {
        List<LocalDateTime> fileNames = getSavedFiles();
        for (int i = 0; i < MAX_SAVED; i++) {
            JButton slot = new JButton();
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
            }
            slot.setText(title + " - " + slotInfo);
            slot.setFont(new Font(FONT_FAMILY, Font.PLAIN, 16));


            container.add(slot);
        }
    }

    private void addButtons() {
        JButton cancel = new JButton("VOLVER");
        JPanel bar = new JPanel(new BorderLayout());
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
}
