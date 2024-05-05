package es.ucm.camelup.multiplayer.server;


import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

import static es.ucm.camelup.properties.GameProperties.PORT;

public class Servidor implements Runnable {
	ArrayList<ServerThread> clients = new ArrayList<>();
	ServerSocket server;
	public Servidor() throws IOException {
		server = new ServerSocket(PORT);
	}
	@Override
	public void run() {
		try {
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

	public void closeJoinServer() {
		// el serversocket sirve solo para crear la lista de jugadores,
		// por ello tras empezar el juego, lo cerramos para liberar el puerto
        try {
            server.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

