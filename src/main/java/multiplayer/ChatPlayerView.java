package multiplayer;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.Player;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class ChatPlayerView extends JPanel implements Runnable, ActionListener{
	
	private JTextArea chat; //Muestra como se va desarrollando la partida y los msg de los jugadores
	private JButton enviarBtn;
	private JTextField msgJugador;
	private Game game;
	
	public ChatPlayerView(Game game){
		
		this.game = game;
		init();
	}
	
	private void init() {
		JLabel texto=new JLabel("CHAT");
		add(texto);
		
		chat = new JTextArea(11,16);
		chat.setEditable(false);
		add(new JScrollPane(chat), BorderLayout.CENTER);
		
		msgJugador = new JTextField("comenta aqui", 20);

		add(msgJugador);		
	
		enviarBtn=new JButton("Enviar");
		
		enviarBtn.addActionListener(this);
		
		add(enviarBtn);	
		
		Thread hilo = new Thread(this);
		
		hilo.start();
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		try {
			PaqueteDatos data = new PaqueteDatos();
			try {
				InetAddress myIp = InetAddress.getLocalHost();
				String Ip = myIp.getHostAddress();
				data.setIp(Ip);
			}
			catch (Exception e1) {
				System.out.println(e1.getMessage());
			}
			
			data.setMsg(msgJugador.getText()); 
			
			Player player = game.getCurrPlayer();
			data.setNick(player.getAlias());
			
			Socket s = new Socket("192.168.252.1", 9999); //Ip del servidor al que queremos conectarnos
			
			ObjectOutputStream datos_a_enviar = new ObjectOutputStream(s.getOutputStream());
			datos_a_enviar.writeObject(data);

			s.close();		
			
		} catch (UnknownHostException e1) {
			
			e1.printStackTrace();
		} catch (IOException e1) {
			
			System.out.println(e1.getMessage());
		}
	}

	@Override
	public void run() {
		try {
			ServerSocket client_server = new ServerSocket(9090);
			PaqueteDatos datos_recibidos;
			
			while(true) {
				Socket receptor = client_server.accept();
				
				ObjectInputStream entrada_datos = new ObjectInputStream(receptor.getInputStream());
				
				datos_recibidos = (PaqueteDatos) entrada_datos.readObject();
				
				if(chat.getText().equals("")) {
					chat.append(datos_recibidos.getNick() + ": " + datos_recibidos.getMsg());
				}
				else {
					chat.append("\n" + datos_recibidos.getNick() + ": " + datos_recibidos.getMsg());
				}

				receptor.close();
			}
		} catch (IOException | ClassNotFoundException e) {
			
			e.printStackTrace();
		}
	}
}
