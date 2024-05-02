package es.ucm.camelup.multiplayer.server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;


// Bucle para escuchar al cliente (recibe las acciones del cliente)
public class ServerThread extends Thread {
    private Socket socket;
    private ArrayList<ServerThread> threadList;
    public ObjectOutputStream output;

    public ServerThread(Socket socket, ArrayList<ServerThread> threads) {
        this.socket = socket;
        this.threadList = threads;
    }

    @Override
    public void run() {
        try {
            ObjectInputStream entrada_datos = new ObjectInputStream(socket.getInputStream());
            output = new ObjectOutputStream(socket.getOutputStream());

            //inifite loop for server
            while(true) {
                printToAllClients(entrada_datos.readObject());
            }


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                output.close();
                socket.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    // notifica a todos los clientes de la acción
    private void printToAllClients(Object datos) throws IOException {
        for( ServerThread sT: threadList) {
            sT.output.writeObject(datos);
        }

    }
}
