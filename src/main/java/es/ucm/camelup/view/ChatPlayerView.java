package es.ucm.camelup.view;

import es.ucm.camelup.logic.events.Event;
import es.ucm.camelup.logic.events.EventListener;
import es.ucm.camelup.multiplayer.client.Cliente;
import es.ucm.camelup.multiplayer.events.ChatMessageEvent;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class ChatPlayerView extends JPanel implements ActionListener, EventListener {
	
	private JTextArea chat; //Muestra como se va desarrollando la partida y los msg de los jugadores
	private JButton enviarBtn;
	private JTextField msgJugador;
	private Cliente cliente;

	public ChatPlayerView(Cliente cliente){
		super(new BorderLayout());
		this.setBorder(BorderFactory.createEmptyBorder(0,150,0,150));
		this.cliente = cliente;
		cliente.subscribe(this);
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
		msgJugador = new JTextField("");

		bottom.add(msgJugador, BorderLayout.CENTER);
	
		enviarBtn=new JButton("Enviar");

		enviarBtn.addActionListener(this);

		bottom.add(enviarBtn, BorderLayout.EAST);
		add(bottom, BorderLayout.SOUTH);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
        InetAddress myIp = null;
        try {
            myIp = InetAddress.getLocalHost();
        } catch (UnknownHostException ex) {
            throw new RuntimeException(ex);
        }
        String Ip = myIp.getHostAddress();

		cliente.sendPackage(new ChatMessageEvent(cliente.getPlayerAlias(), msgJugador.getText()));
	}


	@Override
	public void update(Event event) {
		if (event instanceof ChatMessageEvent ev) {
			if(chat.getText().equals("")) {
				chat.append(ev.playerAlias + ": " + ev.msg);
			}
			else {
				chat.append("\n" + ev.playerAlias + ": " + ev.msg);
			}
		}
	}
}
