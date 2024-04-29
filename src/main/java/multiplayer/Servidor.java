package multiplayer;


import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.net.*;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashSet;
import java.util.HashMap;

public class Servidor  {

	public static void main(String[] args) {
	
		MarcoServidor mimarco=new MarcoServidor();
		
		mimarco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			
	}	
}

class MarcoServidor extends JFrame implements Runnable{
	
	private	JTextArea acciones_partida;
	private HashSet<String> IpSet ;
	
	public MarcoServidor(){
		
		setBounds(1200,300,280,350);				
			
		JPanel milamina= new JPanel();
		
		milamina.setLayout(new BorderLayout());
		
		acciones_partida=new JTextArea();
		
		milamina.add(acciones_partida,BorderLayout.CENTER);
		
		add(milamina);
		
		setVisible(true);
		
		IpSet = new HashSet<>();
		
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
				
				IpSet.add(datos_recibidos.getIp());
					
				if(!datos_recibidos.getMsg().contains("Conectado")) {
					for(String ip : IpSet) {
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

