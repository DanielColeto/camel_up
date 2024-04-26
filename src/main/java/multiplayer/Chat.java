package multiplayer;

import multiplayer.ChatPlayerView;
import es.ucm.camelup.logic.Game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.*;
import javax.swing.InputMap;


public class Chat extends JPanel {

	private JFrame container;
	private Game game;
	
	public Chat(Game game) {
		this.game = game;
		init();

	}
	
	private void init() {
		this.setBounds(600,300,280,350);
		
		ChatPlayerView chat_for_player = new ChatPlayerView(game);
		
		this.add(chat_for_player);
		
		this.setVisible(true);
	}

}
