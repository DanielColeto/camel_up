package es.ucm.camelup.view;

import es.ucm.camelup.logic.snapshot.GameSnapshot;
import es.ucm.camelup.logic.snapshot.SaveLoadManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.time.Instant;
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
    }

    private void addSavedGames() {
        JPanel container = new JPanel(new GridLayout(MAX_SAVED,1));
        container.setBackground(DARK_ORANGE);
        fillContainer(container);
        this.add(container, BorderLayout.CENTER);
    }

    private void fillContainer(JPanel container) {
        List<GameSnapshot> games = SaveLoadManager.getSavedFiles();
        for (int i = 0; i < MAX_SAVED; i++) {

            JPanel panel;
            if (i < games.size()) {
                Instant instant = Instant.ofEpochSecond(games.get(i).timestamp);
                String savedFile = SAVE_FORMATTER.format(instant) + ".json";
                panel = new SavedGameView(true, games.get(i).gameAlias, instant);
                ((SavedGameView) panel).slot.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        welcomeView.loadSelectedGame(savedFile);
                    }
                });
                ((SavedGameView) panel).deleteBtn.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        if (showConfirmDialog("Quiere eliminar esta partida?", "INFO")) {
                            deleteFileAndReloadView(savedFile);
                        }
                    }
                });
            } else {
                panel = new JPanel(new BorderLayout());
                panel.setBackground(DARK_ORANGE);
                JButton slot = new JButton();
                slot.setEnabled(false); // no se puede hacer click
                panel.add(slot, BorderLayout.CENTER);
                slot.setText("VACIO");
                slot.setFont(new Font(FONT_FAMILY, Font.PLAIN, 16));
            }
            container.add(panel);
        }
    }



    private void deleteFileAndReloadView(String fileName) {
        File myObj = new File(SAVE_DIR + fileName);
        if (myObj.delete()) {
            this.removeAll();
            addSavedGames();
            this.revalidate();
            this.repaint();
        } else {
            showDialog("Ha ocurrido un error al intentar eliminar partida", "ERROR");
        }
    }
}
