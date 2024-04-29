package multiplayer;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.view.MainView;

public class ServidorView extends JFrame implements Runnable{
	
	private	JTextArea acciones_partida;
	private HashMap<String, String> IpMap ; //<ip, nick>


	
	public ServidorView(){
		
		setBounds(1200,300,280,350);				
			
		JPanel milamina= new JPanel();
		
		milamina.setLayout(new BorderLayout());
		
		acciones_partida=new JTextArea();
		
		milamina.add(acciones_partida,BorderLayout.CENTER);
		
		add(milamina);
		
		setVisible(true);
		
		IpMap = new HashMap<>();
		
		Thread hilo = new Thread(this);
		
		hilo.start();
		
		}

	@Override
	public void run() {
		
		try {
			ServerSocket server = new ServerSocket(9999);
			
			PaqueteDatos datos_recibidos;
			
			while(true) {
				Socket receptor = server.accept();
				
				ObjectInputStream entrada_datos = new ObjectInputStream(receptor.getInputStream());
				
				datos_recibidos = (PaqueteDatos) entrada_datos.readObject();	
				
				if(acciones_partida.getText().equals("")) {
					acciones_partida.append(datos_recibidos.getNick() + ": " + datos_recibidos.getMsg());
				}
				else {
					acciones_partida.append("\n" + datos_recibidos.getNick() + ": " + datos_recibidos.getMsg());
				}
				
				
				IpMap.put(datos_recibidos.getIp(), datos_recibidos.getNick());

				
				/*if(nPlayersLeft == 0) {
					startGame();
				}*/
				
				if(!datos_recibidos.getMsg().contains("Conectado")) {
					for(String ip : IpMap.keySet()) {
						Socket data_to_players = new Socket(ip, 9090);
						ObjectOutputStream datos_a_enviar_jugadores = new ObjectOutputStream(data_to_players.getOutputStream());
						datos_a_enviar_jugadores.writeObject(datos_recibidos);
						data_to_players.close();
					}
				}
				receptor.close();
			}
			
		} catch (IOException | ClassNotFoundException e) {
			
			e.printStackTrace();
		}
		
	}
}
