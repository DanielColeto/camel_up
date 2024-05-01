package es.ucm.camelup.view;

import static es.ucm.camelup.properties.GameProperties.FONT_FAMILY;
import static es.ucm.camelup.properties.GameProperties.GAME_TITLE;
import static es.ucm.camelup.properties.GameProperties.SAVE_FORMAT;
import static es.ucm.camelup.view.DialogUtils.showDialog;

import java.awt.Color;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.net.URI;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import es.ucm.camelup.logic.Game;


public class SettingsView extends JDialog{
	
	private JPanel view;  
	private MainView mainView;
    private Game game;
    
    Color optionHoverColor = new Color(250,235,190);
    Color optionNormalColor = Color.BLACK;

	public SettingsView(Game game, MainView mainView){
		this.game = game;
		this.mainView = mainView;
        init();  
	}
	
    private void init() {
    	//Configuramos la nueva ventana
		this.setSize(new Dimension(500, 350));
	    this.setLocationRelativeTo(null);
	    this.setBackground(new Color(251,176,92));
	    
	    String title = "Ajustes";
	    this.setTitle(title);
         
    	view = new JPanel(new GridLayout(4,1));
    	
    	this.getContentPane().setBackground(new Color(251,176,92));
    	
    	JLabel titleLabel = new JLabel(GAME_TITLE);
        titleLabel.setPreferredSize(new Dimension(500, 50));
        titleLabel.setFont(new Font(FONT_FAMILY, Font.PLAIN, 32));
        // Centramos
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        view.add(addRulesLabel());
        if(!game.isOnline()) {
            view.add(addSaveGameLabel());
        } 
        view.add(addRestartLabel());
        view.add(addExitLabel());
        
        view.setBackground(new Color(251,176,92));
        
        this.add(view);
        
        setModal(true);
        setVisible(true);
    }
    
    private JLabel addRulesLabel() {
        JLabel lbl = new JLabel("REGLAS");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
            	try {
                    Desktop.getDesktop().browse(URI.create("https://github.com/UCM-FDI-DISIA/project-camelup_gp/wiki/Reglas-Originales"));
                    setVisible(false);
                    dispose();
                } catch (IOException ex) {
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

        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
            	 System.exit(0);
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
    
    private JLabel addRestartLabel() {
        JLabel lbl = new JLabel("SALIR PARTIDA");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
            	mainView.initFrame();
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
    
    private JLabel addSaveGameLabel() {
        JLabel lbl = new JLabel("GUADAR PARTIDA");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
            	try {
                    game.saveGame(LocalDateTime.now().format(DateTimeFormatter.ofPattern(SAVE_FORMAT)) + ".json");
                    showDialog("La partida se ha guardado correctamente", "INFO");
                } catch (IOException ex) {
                    showDialog(ex.getMessage(), "ERROR");
                }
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
