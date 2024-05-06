package es.ucm.camelup.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;

import static es.ucm.camelup.properties.GameProperties.DARK_ORANGE;

public class AudioSettingsView extends JPanel{
    private static float lastVolumeLevel = 75;
    MainView mainView;
    public AudioSettingsView(MainView mainView) {
        super(new GridLayout(2,1));
        this.mainView = mainView;
        init();
    }
    private void init() {
        setSize(new Dimension(300, 200));
        JPanel audioBtns = new JPanel();
        setOpaque(false);

        JSlider volumeSlider = new JSlider(0, 100, (int) lastVolumeLevel); // Volumen del 0% al 100% con un valor inicial del 75%
        volumeSlider.setMajorTickSpacing(25);
        volumeSlider.setMinorTickSpacing(5);
        volumeSlider.setPaintTicks(true);
        volumeSlider.setPaintLabels(true);
        volumeSlider.setOpaque(false);

        // Listener para el JSlider que ajusta el volumen
        volumeSlider.addChangeListener(e -> {
            if (!volumeSlider.getValueIsAdjusting()) {
                lastVolumeLevel = volumeSlider.getValue();  // Guarda el último nivel de volumen
                float volume = lastVolumeLevel / 100f; // Convertimos a escala 0.0 a 1.0
                mainView.setVolume(volume); // Ajusta el volumen
            }
        });

        JToggleButton toggleMusicButton = new JToggleButton("Audio", false);
        toggleMusicButton.setForeground(Color.GREEN);
        toggleMusicButton.setBackground(DARK_ORANGE);

        toggleMusicButton.addItemListener(e -> {
            mainView.toggleMusic(e.getStateChange() == ItemEvent.SELECTED);
            if (lastVolumeLevel != 0) {
                toggleMusicButton.setSelected(false);
                lastVolumeLevel = 0;
                toggleMusicButton.setForeground(Color.RED);
            } else {
                toggleMusicButton.setSelected(false);
                lastVolumeLevel = volumeSlider.getValue();
                toggleMusicButton.setForeground(Color.GREEN);
            }
        });

        audioBtns.add(volumeSlider);
        audioBtns.add(toggleMusicButton);
        audioBtns.setBackground(DARK_ORANGE);

        this.add(audioBtns, BorderLayout.CENTER);

        this.revalidate();
        this.repaint();
    }
}
