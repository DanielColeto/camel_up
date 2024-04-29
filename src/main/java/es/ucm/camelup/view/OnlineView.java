package es.ucm.camelup.view;

import static es.ucm.camelup.properties.GameProperties.FONT_FAMILY;

import multiplayer.PaqueteDatos;
import multiplayer.Servidor;


import java.net.InetAddress;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.EmptyBorder;

import es.ucm.camelup.logic.gameObjects.Bot;
import es.ucm.camelup.logic.gameObjects.Player;

public class OnlineView extends JPanel {
	 	private MainView mainView;
	 	private JLayeredPane view;
	 	JTextField nick;
	 	JTextField ipHost;
	 	
	    Color optionHoverColor = Color.ORANGE;
	    Color optionNormalColor = Color.BLACK;

	    public OnlineView(MainView mainView) {
	        super(new BorderLayout());
	        this.mainView = mainView; 
	        init();
	    }

	    private void init() {
	    	this.removeAll();
	       // this.setBorder(new EmptyBorder(20, 40, 5, 50));
	    	this.view = new JLayeredPane();
	
	    	addGameNameTextField();
	    	addNickTextField();
	    	addBtns();
	    	
	        this.add(this.view);
	        this.repaint();
	        this.revalidate();
	        
	    	//startGame();
		}
	    
	    private void addGameNameTextField() {
	    
	        JPanel panel = new JPanel();
	        panel.setLayout(new FlowLayout());
	        JLabel msgGameNme= new JLabel("Nombre de la partida o IP: ");
	        msgGameNme.setFont(new Font(FONT_FAMILY, Font.PLAIN, 16));
	        msgGameNme.setHorizontalAlignment(SwingConstants.CENTER);
	        
	        ipHost = new JTextField("Escriba el nombre de la partida o la IP", 15);
	        
	        panel.add(msgGameNme);
	        panel.add(ipHost);
	        
	        panel.setBounds(20, -10, 300, 80);
	        
	        this.view.add(panel, JLayeredPane.DEFAULT_LAYER);
	    }
	    
	    private void addNickTextField() {
	    	 JPanel panel = new JPanel();
		        panel.setLayout(new FlowLayout());
		        JLabel msgNick= new JLabel("Nick");
		        msgNick.setFont(new Font(FONT_FAMILY, Font.PLAIN, 16));
		        msgNick.setHorizontalAlignment(SwingConstants.CENTER);
		        
		        nick = new JTextField("Introduzca aquí su nick", 15);
		        
		        panel.add(msgNick);
		        panel.add(nick);
		        
		        panel.setBounds(80, 60, 180, 80);
		        
		        this.view.add(panel, JLayeredPane.DEFAULT_LAYER);
	    }
	    private void addBtns() {
	    	//Creamos los botones para que el jugador pueda escoger si crear o unirse a una partida
	    	JButton crear = new JButton("crear");
	    	crear.setBounds(95,150,70,20);
	    	
	    	
	    	JButton unirse = new JButton("unirse");
	    	unirse.setBounds(175,150,70,20);
	    	
	    	//Si el jugador decide crear la partida, crea el servidor donde el resto de jugadores se unirán
	    	crear.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					Servidor servidorPartida = new Servidor();
					
					connectPlayer();	
				}
			});
	    	
	    	
	    	unirse.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					connectPlayer();
					startGame();
				}
			});
	    	
	    	
	    	this.view.add(crear, JLayeredPane.PALETTE_LAYER);
	        this.view.add(unirse, JLayeredPane.PALETTE_LAYER);

	    }
	    
	    private void connectPlayer() {
	    	try {
				PaqueteDatos data = new PaqueteDatos();
				try {
					InetAddress myIp = InetAddress.getLocalHost();
					String Ip = myIp.getHostAddress();
					data.setIp(Ip);
				}
				catch (Exception e) {
					System.out.println(e.getMessage());
				}
				data.setMsg("Conectado");
				
				data.setNick(nick.getText());
				
				Socket s = new Socket(ipHost.getText(), 9999);
				
				ObjectOutputStream datos_a_enviar = new ObjectOutputStream(s.getOutputStream());
				datos_a_enviar.writeObject(data);

				s.close();
				
			} catch (UnknownHostException e1) {
				
				e1.printStackTrace();
			} catch (IOException e1) {
				
				System.out.println(e1.getMessage());
			}
	    }
	    private void startGame() {
	    	this.setPreferredSize(new Dimension(500, 250));

	        JLabel l = new JLabel("h");
	        this.add(l, BorderLayout.CENTER);

	        List<Player> jugadores = new ArrayList<>();

			
			for (int i = 0; i < 4; i++) {
               String texto = "juan" + String.valueOf(i+1);

               Player jugador_i;

          
               jugador_i = new Player(texto, i + 1);
               
               // Puedes realizar alguna acciÃ³n con las respuestas aquÃ­
               jugadores.add(jugador_i);
           }
			
			mainView.initGame(jugadores);
   }
	    
}
