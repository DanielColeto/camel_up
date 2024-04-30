package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.multiplayer.client.Cliente;

import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.List;

import static es.ucm.camelup.properties.GameProperties.GAME_ALIAS;

public class MainView extends JFrame {
    /**
     * La vista principal que controla las otras vistas
      */
    public MainView(){
        super(GAME_ALIAS);
        initFrame();
    }

    public void initFrame() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        addMusic();
        setView(new WelcomeView(this), false);

        // Mostramos la vista
        this.setVisible(true);
    }

    public void initGame(List<Player> jugadores) {
        // Mostramos el tablero
        GameView gameView = new GameView(jugadores);
        gameView.init(this);
        setView(gameView, true);
                
        gameView.checkBots();
        
        
        
    }

    public void initOnlineGame(List<Player> jugadores, Cliente cliente) {
        // Mostramos el tablero
        GameView gameView = new GameView(jugadores, cliente);
        gameView.init(this);
        setView(gameView, true);
    }

    public void loadGame(String fileName) throws IOException {
        // Mostramos el tablero
        GameView gameView = new GameView(null);
        gameView.loadGame(fileName);
        gameView.init(this);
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
              File audioFile = new File("src/main/resources/audioJuego/musica.wav");
              AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
              Clip clip = AudioSystem.getClip();
              clip.open(audioStream);
              clip.loop(Clip.LOOP_CONTINUOUSLY); 
          } catch (UnsupportedAudioFileException | LineUnavailableException | IOException e) {
              e.printStackTrace();
          }
    }
}
