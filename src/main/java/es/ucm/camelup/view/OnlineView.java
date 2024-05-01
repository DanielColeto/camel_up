package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.multiplayer.client.Cliente;
import es.ucm.camelup.multiplayer.events.NewClientConnectedEvent;
import es.ucm.camelup.multiplayer.events.StartGameEvent;
import es.ucm.camelup.multiplayer.server.Servidor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.net.InetAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.List;

import static es.ucm.camelup.properties.GameProperties.FONT_FAMILY;
import static es.ucm.camelup.view.DialogUtils.showDialog;

public class OnlineView extends JPanel {
		private MainView mainView;
		private JPanel view;
		JTextField nick;
		JTextField ipHost;
		Cliente cliente;
		Servidor servidor;
		String serverIp;
		
		Color optionHoverColor = new Color(250,235,190);
	    Color optionNormalColor = Color.BLACK;

	    public OnlineView(MainView mainView) {
	        super(new BorderLayout());
	        this.mainView = mainView; 
	        init();
	    }

	    private void init() {
	    	this.removeAll();
	       // this.setBorder(new EmptyBorder(20, 40, 5, 50));
	    	this.view = new JPanel(new GridLayout(3,1));
	
	    	addGameNameTextField();
	    	addNickTextField();
	    	addBtns();
	    	
	    	view.setBackground(new Color(251,176,92));
	        this.add(this.view);
	        this.repaint();
	        this.revalidate();
	        
	    	//startGame();
		}
	    
	    private void addGameNameTextField() {
	    
	        JPanel panel = new JPanel();
	        panel.setLayout(new FlowLayout());
	        JLabel msgGameNme= new JLabel("IP: ");
	        msgGameNme.setFont(new Font(FONT_FAMILY, Font.PLAIN, 16));
	        msgGameNme.setHorizontalAlignment(SwingConstants.CENTER);
	        
	        ipHost = new JTextField("127.0.0.1", 15);
	        ipHost.setBackground(new Color(250,235,190));
	        
	        panel.add(msgGameNme);
	        panel.add(ipHost);
	        
	        //panel.setBounds(20, -10, 300, 80);
	        panel.setBackground(new Color(251,176,92));
	        this.view.add(panel);
	    }
	    
	    private void addNickTextField() {
	    	 JPanel panel = new JPanel();
		        panel.setLayout(new FlowLayout());
		        JLabel msgNick= new JLabel("Nick:");
		        msgNick.setFont(new Font(FONT_FAMILY, Font.PLAIN, 16));
		        msgNick.setHorizontalAlignment(SwingConstants.CENTER);
		        
		        nick = new JTextField("player", 15);
		        nick.setBackground(new Color(250,235,190));
		        
		        panel.add(msgNick);
		        panel.add(nick);
		        
		        //panel.setBounds(80, 60, 180, 80);
		        panel.setBackground(new Color(251,176,92));
		        this.view.add(panel);
	    }
	    
	    private JLabel addJoinGameLabel() {
	        JLabel lbl = new JLabel("UNIRSE");
	        lbl.setForeground(optionNormalColor);

	        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 18));
	        //lbl.setHorizontalAlignment(SwingConstants.CENTER);

	        lbl.setPreferredSize(new Dimension(100, 50));
	        lbl.addMouseListener(new MouseListener() {
	            @Override
	            public void mouseClicked(MouseEvent e) {
	            	joinGame();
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
	    
	    private JLabel addCreateGameLabel() {
	        JLabel lbl = new JLabel("CREAR");
	        lbl.setForeground(optionNormalColor);

	        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 18));
	        //lbl.setHorizontalAlignment(SwingConstants.CENTER);

	        lbl.setPreferredSize(new Dimension(100, 50));
	        lbl.addMouseListener(new MouseListener() {
	            @Override
	            public void mouseClicked(MouseEvent e) {
	            	setupServer();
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
	    
	    
	    private void addBtns() {
	    	JPanel bottomBar = new JPanel(new BorderLayout());
	    	bottomBar.add(addCreateGameLabel(), BorderLayout.WEST);
	    	bottomBar.add(addJoinGameLabel(), BorderLayout.EAST);
	    	bottomBar.setBackground(new Color(251,176,92));
	    	
	    	view.add(bottomBar);
	    }
	    private String getClientIp() {
	    	InetAddress myIp = null;
			try {
			myIp = InetAddress.getLocalHost();
			} catch (UnknownHostException e) {
			throw new RuntimeException(e);
			}
			
			String Ip = myIp.getHostAddress();
			return Ip;
	    }
	   private void connectPlayer(boolean guest) {
			
			this.serverIp = guest ? ipHost.getText() : getClientIp();
		    // para que funcione con jugadores con el mismo nombre
		    String networkId = nick.getText() + System.currentTimeMillis();
			cliente = new Cliente(nick.getText(), networkId, serverIp);
		   	addLobby(guest, networkId);
	    }
		public void startGame(List<Player> jugadores, long seed) {
			mainView.initOnlineGame(jugadores, cliente, seed);
		}

   private void setupServer() {
		boolean guest = false;
	    // nuevo hilo para ejecutar el servidor
	    this.servidor = new Servidor();
		Thread capturaJugadores = new Thread(servidor);
		capturaJugadores.start();
		connectPlayer(guest);
   }

	private void joinGame() {
		boolean guest = true;
		try {
			connectPlayer(guest);
		} catch (Exception e) {
			showDialog("No se ha podido restablecer conexion con el servidor. Revise la ip.", "ERROR");
		}

	}

	private void addLobby(boolean guest, String networkId) {
		LobbyView lobby = new LobbyView(this, guest, serverIp);
		cliente.subscribe(lobby);
		cliente.sendPackage(new NewClientConnectedEvent(nick.getText(), networkId));

		this.removeAll();
		this.add(lobby);
		this.revalidate();
		this.repaint();
	}

	public void serverStartGame(List<Player> players) {
		long seed = System.currentTimeMillis();
		cliente.sendPackage(new StartGameEvent(players, seed));
	}
}
