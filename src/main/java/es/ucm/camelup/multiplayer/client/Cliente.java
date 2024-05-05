package es.ucm.camelup.multiplayer.client;

import es.ucm.camelup.logic.events.Event;
import es.ucm.camelup.logic.events.EventListener;
import es.ucm.camelup.multiplayer.data.PaqueteDatos;
import es.ucm.camelup.multiplayer.events.PlayerExitedEvent;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

import static es.ucm.camelup.properties.GameProperties.PORT;

public class Cliente implements Runnable {
    List<EventListener> observadores = new ArrayList<>();
    private ObjectOutputStream outputStream;
    private ObjectInputStream inputStream;

    private String playerAlias;
    private String networkIdentifier;
    private Socket socket;
    public Cliente(String playerAlias, String networkIdentifier, String ip) {
        this.playerAlias = playerAlias;
        this.networkIdentifier = networkIdentifier;
        setSocketConnection(ip);
    }

    private void setSocketConnection(String ip) {
        try {
            socket = new Socket(ip, PORT); //Ip del servidor al que queremos conectarnos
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

    public void sendPackage(Object data) {
        try {
            outputStream.writeObject(data);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void close() {
        try {
            outputStream.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        // Bucle para escuchar respuestas del servidor(acciones de otros jugadores)
        try {
            while(true) {
                Object response = inputStream.readObject();
                if (response instanceof PaqueteDatos) {

                } else if (response instanceof Event ev) {
                    notifyObservers(ev);
                }
            }
        } catch (IOException e) {
            // se perdió conexión con el servidor -> terminar partida
            notifyObservers(new PlayerExitedEvent());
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

    public void subscribe(EventListener el) {
        if (!observadores.contains(el))
            observadores.add(el);
    }

    public void unsubscribe(EventListener el) {
        observadores.remove(el);
    }

    public void notifyObservers(Event ev) {
        for (EventListener el: new ArrayList<>(observadores)) {
            el.update(ev);
        }
    }

    public String getPlayerAlias() {
        return playerAlias;
    }

    public String getNetworkIdentifier() {
        return networkIdentifier;
    }
}
