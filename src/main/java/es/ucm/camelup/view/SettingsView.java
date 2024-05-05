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

    Color optionHoverColor = Color.GRAY;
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
	    String title = "Ajustes";
	    this.setTitle(title);
        // añadimos fondo
        String imagePath = "/imagenes/auxiliares/background.png";
        ImageIcon icono = new ImageIcon(getClass().getResource(imagePath));
        Image image = icono.getImage(); // transform it
        Image newimg = image.getScaledInstance(500, 300,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
        icono = new ImageIcon(newimg);  // transform it back

        Container backImage = new JLabel(icono);
        backImage.setLayout(new BorderLayout());
        backImage.setPreferredSize(new Dimension(500, 300));
        this.setContentPane(backImage);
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
        view.setOpaque(false);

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
        JLabel lbl = new JLabel("GUARDAR PARTIDA");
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
        JPanel audioBtns = new JPanel(new GridLayout(2,1));
        //audioSettingsDialog.setLayout(new GridLayout(3, 1));
        
        // Personalización del fondo y los colores
        audioSettingsDialog.getContentPane().setBackground(DARK_ORANGE); // Color arena del desierto
        
        JSlider volumeSlider = new JSlider(0, 100, (int) lastVolumeLevel); // Volumen del 0% al 100% con un valor inicial del 75%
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
        
        audioSettingsDialog.add(audioBtns, BorderLayout.CENTER);
        
        audioSettingsDialog.add(addReturnButton(), BorderLayout.SOUTH);


        audioSettingsDialog.setLocationRelativeTo(this);
        audioSettingsDialog.setVisible(true);
        this.revalidate();
        this.repaint();
    }
    
    private JLabel addReturnButton() {
    	JLabel lbl = new JLabel("Volver");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(optFont);
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                setVisible(false);
                dispose();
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
    
 }
