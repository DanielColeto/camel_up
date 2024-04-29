package multiplayer;


import javax.swing.*;

import es.ucm.camelup.view.MainView;

import java.awt.*;
import java.io.IOException;
import java.net.*;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;

public class Servidor  {

	private MainView mainView;
	private ServidorView view;
	private Integer nPlayers; 
	
	public Servidor() {
		view = new ServidorView();
		view.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}

