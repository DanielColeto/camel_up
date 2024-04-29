package es.ucm.camelup.multiplayer.server;


import es.ucm.camelup.view.MainView;

import javax.swing.*;

public class Servidor  {

	private MainView mainView;
	private ServidorView view;
	private Integer nPlayers; 
	
	public Servidor() {
		view = new ServidorView();
		view.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}

