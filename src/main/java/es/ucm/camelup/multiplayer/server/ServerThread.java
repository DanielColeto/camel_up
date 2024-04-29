package es.ucm.camelup.multiplayer.server;

import es.ucm.camelup.multiplayer.PaqueteDatos;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;


// Bucle para escuchar al cliente (recibe las acciones del cliente)
public class ServerThread extends Thread {
    private Socket socket;
    private ArrayList<ServerThread> threadList;
    private ObjectOutputStream output;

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
                //Reading the input from Client
                PaqueteDatos datos_recibidos = (PaqueteDatos) entrada_datos.readObject();

                printToAllClients(datos_recibidos);
                // fixme comentar la linea debajo por privacidad
                System.out.println("Server received " + datos_recibidos.getMsg());
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // notifica a todos los clientes de la acción
    private void printToAllClients(PaqueteDatos datos) throws IOException {
        for( ServerThread sT: threadList) {
            sT.output.writeObject(datos);
        }

    }
}
