package es.ucm.camelup.multiplayer.client;

import es.ucm.camelup.multiplayer.PaqueteDatos;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.UnknownHostException;

public class Cliente implements Runnable {
    private ChatPlayerView view;
    private ObjectOutputStream outputStream;
    private ObjectInputStream inputStream;
    public Cliente(ChatPlayerView view) {
        this.view = view;
        setSocketConnection();
    }

    private void setSocketConnection() {
        try {
            Socket socket = new Socket("127.0.0.1", 9999); //Ip del servidor al que queremos conectarnos
            this.outputStream = new ObjectOutputStream(socket.getOutputStream());
            this.inputStream = new ObjectInputStream(socket.getInputStream());
            new Thread(this).start();
            //s.close();
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void sendPackage(PaqueteDatos data) {
        try {
            outputStream.writeObject(data);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void run() {
        // Bucle para escuchar respuestas del servidor(acciones de otros jugadores)
        try {
            while(true) {
                PaqueteDatos response = (PaqueteDatos) inputStream.readObject();
                view.newMsg(response);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                inputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
