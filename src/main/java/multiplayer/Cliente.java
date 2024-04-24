package multiplayer;

import javax.swing.*;
import java.awt.*;
import java.net.DatagramSocket;
import java.net.InetAddress;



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

class LaminaMarcoCliente extends JPanel{
	
	private JTextArea chat; //Muestra como se va desarrollando la partida y los msg de los jugadores
	private JButton enviarBtn;
	private JTextField msgJugador;
	
	public LaminaMarcoCliente(){
	
		JLabel texto=new JLabel("CHAT");
		add(texto);
		
		chat = new JTextArea(12,19);
		chat.setEditable(false);
		add(new JScrollPane(chat), BorderLayout.CENTER);
		
		JLabel textoMsg=new JLabel("TU: ");
		
		add(textoMsg);
		
		msgJugador = new JTextField(20);
		chat.setEditable(true);
	
		add(msgJugador);		
	
		enviarBtn=new JButton("Enviar");
		
		PaqueteDatos data = new PaqueteDatos();
		
		/*try(final DatagramSocket socket = new DatagramSocket()){
			  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
			  ip = socket.getLocalAddress().getHostAddress();
			}*/
		
		data.setIp("192.168.252.1");
		data.setMsg(msgJugador.getText());
		data.setNick("juan");
		
		EnviaTexto event = new EnviaTexto(data);
		
		enviarBtn.addActionListener(event);
		
		add(enviarBtn);	
		
	}
	
	
	
		
		
		
	
	
}