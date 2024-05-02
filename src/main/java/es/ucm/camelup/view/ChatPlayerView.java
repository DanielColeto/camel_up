package es.ucm.camelup.view;

import es.ucm.camelup.logic.events.Event;
import es.ucm.camelup.logic.events.EventListener;
import es.ucm.camelup.multiplayer.client.Cliente;
import es.ucm.camelup.multiplayer.events.ChatMessageEvent;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.text.DefaultCaret;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static es.ucm.camelup.properties.GameProperties.DARK_ORANGE;
import static es.ucm.camelup.properties.GameProperties.LIGHT_ORANGE;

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
		chat.setBackground(LIGHT_ORANGE);
		
		Border border = BorderFactory.createLineBorder(Color.BLACK);
		chat.setBorder(BorderFactory.createCompoundBorder(border,
	            BorderFactory.createEmptyBorder(10, 10, 10, 10)));

		DefaultCaret caret = (DefaultCaret)chat.getCaret(); // para que deslice abajo despues del mensaje
		caret.setUpdatePolicy(DefaultCaret.ALWAYS_UPDATE);

		add(new JScrollPane(chat), BorderLayout.CENTER);

		JPanel bottom = new JPanel(new BorderLayout());
		msgJugador = new JTextField("");
		msgJugador.addActionListener(this);
		msgJugador.setBackground(LIGHT_ORANGE);
		Border borderMsg = BorderFactory.createLineBorder(Color.BLACK);
		msgJugador.setBorder(BorderFactory.createCompoundBorder(borderMsg,
	            BorderFactory.createEmptyBorder(10, 10, 10, 10)));
		bottom.add(msgJugador, BorderLayout.CENTER);
	
		enviarBtn=new JButton("Enviar");

		enviarBtn.addActionListener(this);
		
		enviarBtn.setBackground(DARK_ORANGE);
		Border borderBtn = BorderFactory.createLineBorder(Color.BLACK);
		enviarBtn.setBorder(BorderFactory.createCompoundBorder(borderBtn,
	            BorderFactory.createEmptyBorder(10, 10, 10, 10)));
		
		bottom.add(enviarBtn, BorderLayout.EAST);
		bottom.setBackground(DARK_ORANGE);
		
		add(bottom, BorderLayout.SOUTH);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		cliente.sendPackage(new ChatMessageEvent(cliente.getPlayerAlias(), msgJugador.getText()));
		msgJugador.setText("");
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
