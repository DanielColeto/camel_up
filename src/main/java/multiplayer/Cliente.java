package multiplayer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.*;



public class Cliente {

	public static void main(String[] args) {
		
		MarcoCliente mimarco=new MarcoCliente();
		
		mimarco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}

}


class MarcoCliente extends JFrame{
	
	public MarcoCliente(){
		
		setBounds(600,300,280,350);
				
		LaminaMarcoCliente milamina=new LaminaMarcoCliente();
		
		add(milamina);
		
		setVisible(true);
		}	
	
}

class LaminaMarcoCliente extends JPanel implements Runnable, ActionListener{
	
	private JTextArea chat; //Muestra como se va desarrollando la partida y los msg de los jugadores
	private JButton enviarBtn;
	private JTextField msgJugador;
	
	public LaminaMarcoCliente(){
	
		JLabel texto=new JLabel("CHAT");
		add(texto);
		
		chat = new JTextArea(12,19);
		//chat.setEditable(false);
		add(new JScrollPane(chat), BorderLayout.CENTER);
		
		JLabel textoMsg=new JLabel("TU:  ");
		
		add(textoMsg);
		
		msgJugador = new JTextField("comenta aquí", 20);
		//msgJugador.setEditable(true);
	
		add(msgJugador);		
	
		enviarBtn=new JButton("Enviar");
		
		
		
		/*try(final DatagramSocket socket = new DatagramSocket()){
			  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
			  ip = socket.getLocalAddress().getHostAddress();
			}*/
		
		
		
		//EnviaTexto event = new EnviaTexto(data);
		
		enviarBtn.addActionListener(this);
		
		add(enviarBtn);	
		
		Thread hilo = new Thread(this);
		
		hilo.start();
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		try {
			PaqueteDatos data = new PaqueteDatos();
			data.setIp("192.168.252.1");
			data.setMsg(msgJugador.getText());
			data.setNick("juan");
			Socket s = new Socket(data.getIp(), 9999);
			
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

				
				chat.append("\n" + datos_recibidos.getNick() + ": " + datos_recibidos.getMsg());

				receptor.close();
			}
		} catch (IOException | ClassNotFoundException e) {
			
			e.printStackTrace();
		}
		
		
	}
	
	
	
		
		
		
	
	
}