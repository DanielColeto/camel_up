package multiplayer;

import java.awt.event.*;
import java.io.IOException;
import java.net.*;
import java.io.DataOutputStream;
import java.io.ObjectOutputStream;


public class EnviaTexto implements ActionListener{
	private PaqueteDatos data;
	
	public EnviaTexto() {}
	
	
	public EnviaTexto(PaqueteDatos data) {
		this.data = data;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		try {
			Socket s = new Socket(this.data.getIp(), 9999);
			
			ObjectOutputStream datos_a_enviar = new ObjectOutputStream(s.getOutputStream());
			datos_a_enviar.writeObject(data);

			s.close();
			
		} catch (UnknownHostException e1) {
			
			e1.printStackTrace();
		} catch (IOException e1) {
			
			System.out.println(e1.getMessage());
		}
	}

}
