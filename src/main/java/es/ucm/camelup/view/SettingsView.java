package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.multiplayer.events.PlayerExitedEvent;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;

import static es.ucm.camelup.properties.GameProperties.*;
import static es.ucm.camelup.view.DialogUtils.showConfirmDialog;


public class SettingsView extends JDialog{
	
	private JPanel view;  
	private MainView mainView;
    private Game game;
    private boolean pantallaInicio;
    
    Color optionHoverColor = LIGHT_ORANGE;
    Color optionNormalColor = Color.BLACK;
    Font optFont = new Font(FONT_FAMILY, Font.PLAIN, 18);
    
    private static float lastVolumeLevel = 75;

	public SettingsView(Game game, MainView mainView, boolean pantallaInicio){
		this.game = game;
		this.mainView = mainView;
		this.pantallaInicio = pantallaInicio;
        init();  
	}
	public SettingsView(MainView mainView, boolean pantallaInicio){
		this.mainView = mainView;
		this.pantallaInicio = pantallaInicio;
        init();  
	}
	
    private void init() {
    	//Configuramos la nueva ventana
		this.setSize(new Dimension(500, 300));
	    this.setLocationRelativeTo(null);
	    this.setBackground(DARK_ORANGE);
	    
	    String title = "Ajustes";
	    this.setTitle(title);

    	this.getContentPane().setBackground(DARK_ORANGE);

        setButtonsList();
        
        setModal(true);
        setVisible(true);
    }

    public void setButtonsList() {
        if (view != null) {
            remove(view);
        }
        if(pantallaInicio) {
        	 view = new JPanel(new GridLayout(2,1));
        }
        else {
        	 view = new JPanel(new GridLayout(5,1));
        }

        view.add(addRulesLabel());
        if(!pantallaInicio) {
	        if(!game.isOnline() && !game.isGameEnded()) {
	            view.add(addSaveGameLabel());
	        }
	        view.add(addRestartLabel());
        }
        
        view.add(addAudioLabel());
        if(!pantallaInicio) {
        	view.add(addExitLabel());
        }

        view.setBackground(DARK_ORANGE);

        this.add(view);
        revalidate();
        repaint();
    }
    private JLabel addRulesLabel() {
        JLabel lbl = new JLabel("REGLAS");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(optFont);
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
            	try {
                    //Desktop.getDesktop().browse(URI.create("https://github.com/UCM-FDI-DISIA/project-camelup_gp/wiki/Reglas-Originales"));
                    //setVisible(false);
                    //dispose();
            		File pdfFile = new File(getClass().getResource("/Reglas/Reglas.pdf").toURI());
                    if (pdfFile.exists()) {
                        Desktop.getDesktop().open(pdfFile);
                    } else {
                        System.out.println("El archivo no existe.");
                        // Puedes mostrar un mensaje de error al usuario aquí
                    }
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                } catch (URISyntaxException ex) {
                    throw new RuntimeException(ex);
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lbl.setForeground(optionHoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lbl.setForeground(optionNormalColor);
            }
        });

        return lbl;
    }
    	
    private JLabel addExitLabel() {
        JLabel lbl = new JLabel("CERRAR APLICACION");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(optFont);
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                setVisible(false);
                if (showExitDialog()) {
                    if (game.isOnline()) {
                        String playerAlias = game.getCliente().getPlayerAlias();
                        String playerId = game.getCliente().getNetworkIdentifier();
                        game.getCliente().sendPackage(new PlayerExitedEvent(playerAlias, playerId));
                    }
                    dispose();
                    System.exit(0);
                } else {
                    setVisible(true);
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lbl.setForeground(optionHoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lbl.setForeground(optionNormalColor);
            }
        });

        return lbl;
    }

    private boolean showExitDialog() {
        String title = game.isOnline() ? "La partida actual se terminará para TODOS. Quiere salir?" : "La partida actual no se guardará. Quiere salir?";
        return showConfirmDialog(title, "INFO");
    }
    private JLabel addRestartLabel() {
        JLabel lbl = new JLabel("SALIR PARTIDA");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(optFont);
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                setVisible(false);
                if (showExitDialog()) {
                    if (game.isOnline()) {
                        String playerAlias = game.getCliente().getPlayerAlias();
                        String playerId = game.getCliente().getNetworkIdentifier();
                        game.getCliente().sendPackage(new PlayerExitedEvent(playerAlias, playerId));
                    }
                    mainView.initFrame();
                    dispose();
                } else {
                    setVisible(true);
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lbl.setForeground(optionHoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lbl.setForeground(optionNormalColor);
            }
        });

        return lbl;
    }
    
    private JLabel addSaveGameLabel() {
        JLabel lbl = new JLabel("GUADAR PARTIDA");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(optFont);
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                addSaveView();
                /*
                try {
                    //game.saveGame(LocalDateTime.now().format(DateTimeFormatter.ofPattern(SAVE_FORMAT)) + ".json");
                    //showDialog("La partida se ha guardado correctamente", "INFO");
                } catch (IOException ex) {
                    showDialog(ex.getMessage(), "ERROR");
                }
                setVisible(false);
                dispose();
                */
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lbl.setForeground(optionHoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lbl.setForeground(optionNormalColor);
            }
        });

        return lbl;
    }

    private void addSaveView() {
        remove(view);
        view = new SaveGameView(this, game);
        add(view);
        revalidate();
        repaint();
    }
    private JLabel addAudioLabel() {
    	 JLabel lbl = new JLabel("AJUSTES DE AUDIO");
         lbl.setForeground(optionNormalColor);
         
         lbl.setFont(optFont);
         lbl.setHorizontalAlignment(SwingConstants.CENTER);

         lbl.setPreferredSize(new Dimension(100, 50));
         lbl.addMouseListener(new MouseListener() {
             @Override
             public void mouseClicked(MouseEvent e) {
                 // Aquí puedes abrir un nuevo JDialog o JPanel para ajustes de audio
                 showAudioSettings();
             }

             @Override
             public void mousePressed(MouseEvent e) {
                 // Puedes añadir alguna interacción visual al presionar, si deseas
             }

             @Override
             public void mouseReleased(MouseEvent e) {
             }

             @Override
             public void mouseEntered(MouseEvent e) {
                 lbl.setForeground(optionHoverColor);
             }

             @Override
             public void mouseExited(MouseEvent e) {
                 lbl.setForeground(optionNormalColor);
             }
         });

         return lbl;
    }
    private void showAudioSettings() {
        JDialog audioSettingsDialog = new JDialog(this, "Configuración de Audio", true);
        audioSettingsDialog.setSize(new Dimension(300, 200));
        audioSettingsDialog.setLayout(new GridLayout(4, 1));
        
        // Personalización del fondo y los colores
        audioSettingsDialog.getContentPane().setBackground(new Color(245, 222, 179)); // Color arena del desierto
        
        JToggleButton toggleMusicButton = new JToggleButton("Música", true);
        toggleMusicButton.addItemListener(e -> {
            mainView.toggleMusic(e.getStateChange() == ItemEvent.SELECTED);
        });
        toggleMusicButton.setBackground(new Color(210, 180, 140)); // Un color más oscuro de arena
        toggleMusicButton.setForeground(Color.BLACK);
        
        JLabel controlMusicLabel = new JLabel("Control de Música:", SwingConstants.CENTER);
        controlMusicLabel.setOpaque(true);
        controlMusicLabel.setBackground(new Color(233, 194, 123)); // Color claro del desierto
        controlMusicLabel.setForeground(Color.BLACK);
        
        // Ejemplo de controlador de volumen
        JLabel volumeLabel = new JLabel("Volumen:", SwingConstants.CENTER);
        volumeLabel.setOpaque(true);
        volumeLabel.setBackground(new Color(233, 194, 123)); // Color claro del desierto
        volumeLabel.setForeground(Color.BLACK);
        
        JSlider volumeSlider = new JSlider(0, 100, (int) lastVolumeLevel); // Volumen del 0% al 100% con un valor inicial del 75%
        volumeSlider.setMajorTickSpacing(25);
        volumeSlider.setMinorTickSpacing(5);
        volumeSlider.setPaintTicks(true);
        volumeSlider.setPaintLabels(true);
        volumeSlider.setBackground(new Color(245, 222, 179)); // Color arena del desierto
        
        // Listener para el JSlider que ajusta el volumen
        volumeSlider.addChangeListener(e -> {
            if (!volumeSlider.getValueIsAdjusting()) {
                lastVolumeLevel = volumeSlider.getValue();  // Guarda el último nivel de volumen
                float volume = lastVolumeLevel / 100f; // Convertimos a escala 0.0 a 1.0
                mainView.setVolume(volume); // Ajusta el volumen
            }
        });

        // Botón de aceptar
        JButton acceptButton = new JButton("Aceptar");
        acceptButton.setBackground(new Color(210, 180, 140)); //Un color más oscuro de arena
        acceptButton.setForeground(Color.BLACK);
        acceptButton.addActionListener(e -> audioSettingsDialog.dispose());

        audioSettingsDialog.add(controlMusicLabel);
        audioSettingsDialog.add(toggleMusicButton);
        audioSettingsDialog.add(volumeLabel);
        audioSettingsDialog.add(volumeSlider);
        audioSettingsDialog.add(acceptButton);

        audioSettingsDialog.setLocationRelativeTo(this);
        audioSettingsDialog.setVisible(true);
    }
    
 }
