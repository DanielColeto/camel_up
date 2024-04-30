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
import java.net.InetAddress;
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
	        
	        panel.add(msgGameNme);
	        panel.add(ipHost);
	        
	        //panel.setBounds(20, -10, 300, 80);
	        
	        this.view.add(panel);
	    }
	    
	    private void addNickTextField() {
	    	 JPanel panel = new JPanel();
		        panel.setLayout(new FlowLayout());
		        JLabel msgNick= new JLabel("Nick:");
		        msgNick.setFont(new Font(FONT_FAMILY, Font.PLAIN, 16));
		        msgNick.setHorizontalAlignment(SwingConstants.CENTER);
		        
		        nick = new JTextField("player", 15);
		        
		        panel.add(msgNick);
		        panel.add(nick);
		        
		        //panel.setBounds(80, 60, 180, 80);
		        
		        this.view.add(panel);
	    }
	    private void addBtns() {
	    	//Creamos los botones para que el jugador pueda escoger si crear o unirse a una partida
	    	JButton crear = new JButton("CREAR");
	    	//crear.setBounds(95,150,70,20);
	    	
	    	
	    	JButton unirse = new JButton("UNIRSE");
	    	//unirse.setBounds(175,150,70,20);
	    	
	    	//Si el jugador decide crear la partida, crea el servidor donde el resto de jugadores se unir�n
	    	crear.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					setupServer();
				}
			});
	    	
	    	
	    	unirse.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					joinGame();
				}
			});

	    	JPanel bottomBar = new JPanel(new BorderLayout());
			bottomBar.add(crear, BorderLayout.WEST);
			bottomBar.add(unirse, BorderLayout.EAST);
			this.view.add(bottomBar);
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
			cliente = new Cliente(nick.getText(), serverIp);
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
	    LobbyView lobby = new LobbyView(this, guest, serverIp);
		cliente.subscribe(lobby);
		cliente.sendPackage(new NewClientConnectedEvent(nick.getText(), getClientIp()));

	    this.removeAll();
		this.add(lobby);
		this.revalidate();
		this.repaint();
   }

	private void joinGame() {
		boolean guest = true;
		try {
			connectPlayer(guest);
			LobbyView lobby = new LobbyView(this, guest, serverIp);
			cliente.subscribe(lobby);
			cliente.sendPackage(new NewClientConnectedEvent(nick.getText(), getClientIp()));
			this.removeAll();
			this.add(lobby);
			this.revalidate();
			this.repaint();
		} catch (Exception e) {
			showDialog("No se ha podido restablecer conexion con el servidor. Revise la ip.", "ERROR");
		}

	}

	public void serverStartGame(List<Player> players) {
		long seed = System.currentTimeMillis();
		cliente.sendPackage(new StartGameEvent(players, seed));
	}
}
