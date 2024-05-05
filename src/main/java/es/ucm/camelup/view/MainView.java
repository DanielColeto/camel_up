package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.multiplayer.client.Cliente;

import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.List;

import static es.ucm.camelup.properties.GameProperties.GAME_ALIAS;

public class MainView extends JFrame {
    /**
     * La vista principal que controla las otras vistas
      */
	private Clip musicClip;
    public MainView(){
        super(GAME_ALIAS);
        initFrame();
    }

    public void initFrame() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        addMusic();

        // add background
        String imagePath = "/imagenes/auxiliares/background.png";
        ImageIcon icono = new ImageIcon(getClass().getResource(imagePath));
        Image image = icono.getImage(); // transform it
        Image newimg = image.getScaledInstance(500, 250,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
        icono = new ImageIcon(newimg);  // transform it back

        Container backImage = new JLabel(icono);
        backImage.setLayout(new BorderLayout());
        backImage.add(new WelcomeView(this));
        backImage.setPreferredSize(new Dimension(500, 250));
        setView(backImage, false);

        // Mostramos la vista
        this.setVisible(true);
    }

    public void initGame(List<Player> jugadores) {
        // Mostramos el tablero
        GameView gameView = new GameView(this, jugadores);
        gameView.init();
        setView(gameView, true);
                
        gameView.checkBots();
        
        
        
    }

    public void initOnlineGame(List<Player> jugadores, Cliente cliente, long seed) {
        // Mostramos el tablero
        GameView gameView = new GameView(this, jugadores, cliente, seed);
        gameView.init();
        setView(gameView, true);
    }

    public void loadGame(String fileName) throws IOException {
        // Mostramos el tablero
        GameView gameView = new GameView(this, null);
        gameView.loadGame(fileName);
        gameView.init();
        setView(gameView, true);
    }

    private void setView(Container pane, Boolean fullScreen) {
        // Cambia de vista ajustando la ventana a ella
        this.setContentPane(pane);

        if (fullScreen) {
            // Pantalla completa
            this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        } else {
            // Ajusta tamaño al contenido
            this.pack();
            // Centramos la pantalla
            centerFrame();
        }
        // Volvemos a pintar, si lo quitamos, se queda igual la vista
        this.revalidate();
        this.repaint();
    }

    private void centerFrame() {
        // Mueve la ventana al centro de la pantalla
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        this.setLocation(dim.width/2-this.getWidth()/2, dim.height/2-this.getHeight()/2);
    }
    
    
    private void addMusic() {
        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(getClass().getResource("/audioJuego/musica.wav"));
            musicClip = AudioSystem.getClip();  // Usar la referencia de la clase
            musicClip.open(audioStream);
            musicClip.loop(Clip.LOOP_CONTINUOUSLY); 
        } catch (UnsupportedAudioFileException | LineUnavailableException | IOException e) {
            e.printStackTrace();
        }
    }

    public void toggleMusic(boolean on) {
        if (musicClip != null) {
            if (on) {
                if (!musicClip.isRunning()) {
                    musicClip.start();
                }
            } else {
                if (musicClip.isRunning()) {
                    musicClip.stop();
                }
            }
        }
    }
    //public void setVolume(float volume) {
        //if (musicClip != null) {
            //FloatControl gainControl = (FloatControl) musicClip.getControl(FloatControl.Type.MASTER_GAIN);
            //float dB = (float) (Math.log(volume <= 0.0 ? 0.0001 : volume) / Math.log(10.0) * 20.0);
            //gainControl.setValue(dB);
        //}
    //}
    public void setVolume(float volume) {
        if (musicClip != null) {
            FloatControl gainControl = (FloatControl) musicClip.getControl(FloatControl.Type.MASTER_GAIN);
            float maxGain = gainControl.getMaximum();  // Obtén el máximo ganancia permitida

            // Aquí podrías decidir aumentar más allá del 0 dB si el hardware lo permite
            // Por ejemplo, permitir que el volumen máximo sea el 50% más alto del máximo de gain
            float extraGain = maxGain > 0 ? maxGain * 0.5f : 0;  // Aumenta hasta un 50% del máximo si es positivo

            // Calcula el dB desde el porcentaje del volumen
            float dB = (float) (Math.log(volume <= 0.0 ? 0.0001 : volume) / Math.log(10.0) * 20.0);
            dB += extraGain;  // Añade el extraGain si deseas más volumen

            //Asegúrate de no exceder los límites permitidos
            dB = Math.min(dB, maxGain);

            gainControl.setValue(dB);
        }
    }
}
