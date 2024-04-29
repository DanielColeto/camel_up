package es.ucm.camelup.multiplayer.server;


import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Servidor implements Runnable {
	ArrayList<ServerThread> clients = new ArrayList<>();
	@Override
	public void run() {
		try (ServerSocket server = new ServerSocket(9999)) {
			while(true) {
				Socket receptor = server.accept();
				ServerThread serverThread = new ServerThread(receptor, clients);
				//starting the thread
				clients.add(serverThread);
				serverThread.start();
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public void printToAllClients(Object datos) {
		try {
			for( ServerThread sT: clients) {
					sT.output.writeObject(datos);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
}

