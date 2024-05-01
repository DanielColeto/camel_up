package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Bot;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.enums.BotLevel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import es.ucm.camelup.view.OnlineView;
import static es.ucm.camelup.properties.GameProperties.FONT_FAMILY;
import static es.ucm.camelup.properties.GameProperties.GAME_TITLE;

public class OnlineOrLocalView extends JPanel{

    private MainView mainView;
    Color optionHoverColor = new Color(250,235,190);
    Color optionNormalColor = Color.BLACK;

    public OnlineOrLocalView(MainView mainView) {
        super(new BorderLayout());
        this.mainView = mainView; 
        init();
    }

    private void init() {
    	this.removeAll();
        this.setBorder(new EmptyBorder(20, 40, 5, 50));
        this.setBackground(new Color(251,176,92));
        this.setPreferredSize(new Dimension(500, 250));

        JPanel buttonMenu = new JPanel(new GridLayout(2,1));
        buttonMenu.add(localOption());
        buttonMenu.add(onlineOption());

        buttonMenu.setBackground(new Color(251,176,92));
        
        this.add(buttonMenu, BorderLayout.CENTER);
        this.revalidate();
        this.repaint();
    }

    private JLabel localOption() {
        JLabel lbl = new JLabel("LOCAL");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                panelSelectNumeroDeJugadores();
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

    private JLabel onlineOption() {
        JLabel lbl = new JLabel("EN LINEA");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // acción al hacer click
                showOnlineView();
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

    private void showOnlineView() {
        this.removeAll();
        this.setBorder(new EmptyBorder(20, 40, 5, 50));
        this.add(new OnlineView(this.mainView));


        this.revalidate();
        this.repaint();
    }

    public void returnToBaseView() {
        this.removeAll();
        init();

        this.revalidate();
        this.repaint();
    }

    
    private void panelSelectNumeroDeJugadores() {
    	this.removeAll();
    	this.setBorder(new EmptyBorder(10, 20, 20, 20));
    	JPanel selectPlayers = new JPanel(new GridLayout(2,2,10,10));
    	for(Integer i = 2; i <=5; i++) {
    		JButton boton = new JButton(i + " JUGADORES");
    		boton.setForeground(Color.BLUE);
    		selectPlayers.add(boton);
    		Integer num_jugadores = i;
    		boton.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					//mainView.initGame(num_jugadores);
					panelSelectTipoDeJugadores(num_jugadores);
				}
    		});
    	}
    	
    	selectPlayers.setBackground(new Color(251,176,92));
    	this.add(selectPlayers,BorderLayout.CENTER);
    	
    	JLabel num_jugLabel = new JLabel("ELECCIÓN NÚMERO DE JUGADORES");
    	num_jugLabel.setForeground(Color.MAGENTA);
        num_jugLabel.setBorder(new EmptyBorder(0, 0, 20, 0));
        num_jugLabel.setHorizontalAlignment(SwingConstants.CENTER);
		num_jugLabel.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
    	this.add(num_jugLabel, BorderLayout.NORTH);
    	// boton para volver atras

        JButton cancel = new JButton("VOLVER");
        JPanel bar = new JPanel(new BorderLayout());
        bar.add(cancel, BorderLayout.WEST);
        cancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                returnToBaseView();
            }
        });
        
        bar.setBackground(new Color(251,176,92));
        this.add(bar, BorderLayout.SOUTH);

    	this.revalidate();
    	this.repaint();
    }
    
    private void panelSelectTipoDeJugadores(Integer num_jugadores) {
    	this.removeAll();
    	//this.setBorder(new EmptyBorder(20, 40, 50, 50));
    	JPanel panelSeleccion = new JPanel(new GridLayout(3,1));
    	panelSeleccion.setSize(new Dimension(50,50));
    	panelSeleccion.setBackground(new Color(251,176,92));
    	this.add(panelSeleccion,BorderLayout.CENTER);
    	
    	
    	
    	JTextField[] textFields = new JTextField[num_jugadores];
        JComboBox<String>[] comboBoxes = new JComboBox[num_jugadores];

        JPanel avatars= new JPanel(new GridLayout(1,num_jugadores));
        for (Integer i = 0; i < num_jugadores; i++) {
            String imagePath = "/imagenes/jugadores/Jugador " + String.valueOf(i + 1)  + ".png";
            ImageIcon icono = new ImageIcon(getClass().getResource(imagePath));
            Image image = icono.getImage(); // transform it
            Image newimg = image.getScaledInstance(90, 90,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
            icono = new ImageIcon(newimg);  // transform it back

            avatars.add(new JLabel(icono));
        }
        
        avatars.setBackground(new Color(251,176,92));
        panelSeleccion.add(avatars);
    	
    	JPanel selectName= new JPanel(new GridLayout(1,num_jugadores));
    	for (Integer i = 0; i < num_jugadores; i++) {
    		
    		textFields[i] = new JTextField("Jugador " + (i + 1));
    		textFields[i].setBackground(new Color(250,235,190));
    		selectName.add(textFields[i]);
            
    		/*
    		JTextField campoNombre = new JTextField("Jugador " + (i + 1));
    		selectName.add(campoNombre);
    		*/
    	}
    	selectName.setBackground(new Color(251,176,92));
    	panelSeleccion.add(selectName);
    	
    	JPanel selectBot= new JPanel(new GridLayout(1,num_jugadores));
    	selectBot.setBackground(new Color(251,176,92));
    	String[] opciones = {"jugador", "bot"};
        
    	
    	
    	for (Integer i = 0; i < num_jugadores; i++) {
    		/*
    		JComboBox<String> comboBox = new JComboBox<>(opciones);
    		selectBot.add(comboBox);
    		*/
    		comboBoxes[i] = new JComboBox<>(new String[]{"Jugador", "Bot EASY", "Bot MEDIUM", "Bot HARD"});
    		comboBoxes[i].setBackground(new Color(250,235,190));
    		selectBot.add(comboBoxes[i]);
    	}
    	panelSeleccion.add(selectBot);
    	
    	JPanel panelBotonOk = new JPanel();
    	JButton botonOk = new JButton("OK");
    	botonOk.setBackground(new Color(250,235,190));
    	
    	botonOk.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//mainView.initGame(num_jugadores);
				//panelSelectTipoDeJugadores(num_jugadores);
				
		        List<Player> jugadores = new ArrayList<>();

				
				for (int i = 0; i < num_jugadores; i++) {
                    String texto = textFields[i].getText();
                    String seleccion = (String) comboBoxes[i].getSelectedItem();
                    
                    boolean esBot = stringABot(seleccion);
                    Player jugador_i;
                    if(esBot) {
                    	
                    	jugador_i = new Bot(texto, i + 1, determinarLevelBot(seleccion));
                    }
                    else {
                    	jugador_i = new Player(texto, i + 1);
                    }
                    // Puedes realizar alguna acción con las respuestas aquí
                    jugadores.add(jugador_i);
                }
				
				mainView.initGame(jugadores);
			}
		});
    
    	panelBotonOk.setBackground(new Color(251,176,92));
    	panelBotonOk.add(botonOk);
    	this.add(panelBotonOk, BorderLayout.SOUTH);
    	
    	this.revalidate();
    	this.repaint();
    }
    
    private boolean stringABot(String s) {
    	if(s == "Jugador") {
    		return false;
    	}
    	else if(s.startsWith("Bot")) {
    		return true;
    	}
    	else {
    		return false;
    	}
    }
    
    private BotLevel determinarLevelBot(String s) {
    	BotLevel res = null;
    	if(s == "Bot EASY") {
    		res = BotLevel.EASY;
    	}
    	else if(s == "Bot MEDIUM") {
    		res = BotLevel.MEDIUM;
    	}
    	else if (s == "Bot HARD"){
    		res = BotLevel.HARD;
    	}
    	return res;
    }
}
