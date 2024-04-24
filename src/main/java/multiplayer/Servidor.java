package multiplayer;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.net.*;
import java.io.DataInputStream;
import java.io.ObjectInputStream;


public class Servidor  {

	public static void main(String[] args) {
	
		
		MarcoServidor mimarco=new MarcoServidor();
		
		mimarco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			
	}	
}

class MarcoServidor extends JFrame implements Runnable{
	
	public MarcoServidor(){
		
		setBounds(1200,300,280,350);				
			
		JPanel milamina= new JPanel();
		
		milamina.setLayout(new BorderLayout());
		
		areatexto=new JTextArea();
		
		milamina.add(areatexto,BorderLayout.CENTER);
		
		add(milamina);
		
		setVisible(true);
		
		Thread hilo = new Thread(this);
		
		hilo.start();
		
		}
	
	private	JTextArea areatexto;

	@Override
	public void run() {
		
		try {
			ServerSocket server = new ServerSocket(9999);
			
			String nickAux, ipAux, msgAux;
			
			PaqueteDatos datos_recibidos;
			
			while(true) {
				Socket miSocket = server.accept();
				
				ObjectInputStream entrada_datos = new ObjectInputStream(miSocket.getInputStream());
				
				datos_recibidos = (PaqueteDatos) entrada_datos.readObject();
				
				nickAux = datos_recibidos.getNick();
				
				ipAux = datos_recibidos.getIp();
				
				msgAux = datos_recibidos.getMsg();			
				
				/*DataInputStream flujo_entrada = new DataInputStream(miSocket.getInputStream());
				
				String mensaje = flujo_entrada.readUTF();*/
				
				areatexto.append("\n" + ipAux + " " + nickAux + ": " + msgAux );
				
				//Socket msg_todos_jugadores = new Socket(ipAux, 9090);
				
				miSocket.close();
			}
		} catch (IOException | ClassNotFoundException e) {
			
			e.printStackTrace();
		}
	}
}

