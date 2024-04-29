package es.ucm.camelup.multiplayer.client;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.multiplayer.PaqueteDatos;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class ChatPlayerView extends JPanel implements ActionListener{
	
	private JTextArea chat; //Muestra como se va desarrollando la partida y los msg de los jugadores
	private JButton enviarBtn;
	private JTextField msgJugador;
	private Game game;
	private Cliente cliente;

	public ChatPlayerView(Game game){
		super(new BorderLayout());
		this.setBorder(BorderFactory.createEmptyBorder(0,150,0,150));
		this.game = game;
		this.cliente = new Cliente(this);
		init();
	}
	
	private void init() {
		JLabel texto=new JLabel("CHAT");
		texto.setHorizontalAlignment(SwingConstants.CENTER);
		add(texto, BorderLayout.NORTH);
		
		chat = new JTextArea(8,16);
		chat.setEditable(false);
		add(new JScrollPane(chat), BorderLayout.CENTER);



		JPanel bottom = new JPanel(new BorderLayout());
		msgJugador = new JTextField("comenta aqui");

		bottom.add(msgJugador, BorderLayout.CENTER);
	
		enviarBtn=new JButton("Enviar");

		enviarBtn.addActionListener(this);

		bottom.add(enviarBtn, BorderLayout.EAST);
		add(bottom, BorderLayout.SOUTH);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		PaqueteDatos data = new PaqueteDatos();

        InetAddress myIp = null;
        try {
            myIp = InetAddress.getLocalHost();
        } catch (UnknownHostException ex) {
            throw new RuntimeException(ex);
        }
        String Ip = myIp.getHostAddress();
		data.setIp(Ip);

		data.setMsg(msgJugador.getText());

		Player player = game.getCurrPlayer();
		data.setNick(player.getAlias());

		cliente.sendPackage(data);
	}

	public void newMsg(PaqueteDatos datos_recibidos) {

		if(chat.getText().equals("")) {
			chat.append(datos_recibidos.getNick() + ": " + datos_recibidos.getMsg());
		}
		else {
			chat.append("\n" + datos_recibidos.getNick() + ": " + datos_recibidos.getMsg());
		}
	}
}
