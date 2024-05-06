package es.ucm.camelup.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;

import static es.ucm.camelup.properties.GameProperties.DARK_ORANGE;

public class AudioSettingsView extends JPanel{
    private static float lastVolumeLevel = 75;
    private float previousVolumeLevel = lastVolumeLevel;
    MainView mainView;
    public AudioSettingsView(MainView mainView) {
        super(new GridLayout(2,1));
        this.mainView = mainView;
        init();
    }
    private void init() {
        setSize(new Dimension(300, 200));
        setOpaque(false);

        JSlider volumeSlider = new JSlider(0, 100, (int) lastVolumeLevel); // Volumen del 0% al 100%
        volumeSlider.setMajorTickSpacing(25);
        volumeSlider.setMinorTickSpacing(5);
        volumeSlider.setPaintTicks(true);
        volumeSlider.setPaintLabels(true);
        volumeSlider.setBackground(DARK_ORANGE); // Color arena del desierto

        // Listener para el JSlider que ajusta el volumen
        volumeSlider.addChangeListener(e -> {
            if (!volumeSlider.getValueIsAdjusting()) {
                lastVolumeLevel = volumeSlider.getValue();  // Guarda el último nivel de volumen
                float volume = lastVolumeLevel / 100f; // Convertimos a escala 0.0 a 1.0
                mainView.setVolume(volume); // Ajusta el volumen
            }
        });

        JToggleButton toggleMusicButton = new JToggleButton("Audio", lastVolumeLevel > 0);
        toggleMusicButton.setForeground(lastVolumeLevel > 0 ? Color.GREEN : Color.RED);
        toggleMusicButton.setBackground(DARK_ORANGE);

        toggleMusicButton.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                lastVolumeLevel = previousVolumeLevel;
                mainView.setVolume(lastVolumeLevel / 100f);
                volumeSlider.setValue((int) lastVolumeLevel);
                toggleMusicButton.setForeground(Color.GREEN);
            } else {
                previousVolumeLevel = lastVolumeLevel;
                mainView.setVolume(0f);
                lastVolumeLevel = 0;
                volumeSlider.setValue(0);
                toggleMusicButton.setForeground(Color.RED);
            }
        });

        JPanel audioBtns = new JPanel(new GridLayout(2, 1));
        audioBtns.add(volumeSlider);
        audioBtns.add(toggleMusicButton);
        audioBtns.setBackground(DARK_ORANGE);

        this.add(audioBtns, BorderLayout.CENTER);

        this.revalidate();
        this.repaint();
    }
}
