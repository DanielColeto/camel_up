package es.ucm.camelup.view;

import es.ucm.camelup.logic.events.Event;
import es.ucm.camelup.logic.events.EventListener;
import es.ucm.camelup.multiplayer.events.NewClientConnectedEvent;
import es.ucm.camelup.multiplayer.events.StartGameEvent;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LobbyView extends JPanel implements EventListener {
    private JLabel label;
    private JButton startBtn;
    private OnlineView onlineView; // para empezar la partida
    int numPlayers = 0;
    boolean guest = false;
    public LobbyView(OnlineView onlineView, boolean guest) {
        super(new BorderLayout());
        this.onlineView = onlineView;
        this.guest = guest;
        init();
    }
    private void init() {
        label = new JLabel("NUMERO DE JUGADORES CONECTADOS: 0");
        this.add(label, BorderLayout.CENTER);
        startBtn = new JButton("Start");
        startBtn.setEnabled(false);
        if (guest) {
            label.setText("ESPERANDO QUE EL PROPIETARIO EMPIECE LA PARTIDA");
            startBtn.hide();
        }
        startBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onlineView.serverStartGame();
            }
        });

        this.add(startBtn, BorderLayout.SOUTH);
        this.revalidate();
        this.repaint();
    }

    @Override
    public void update(Event event) {
        if (event instanceof NewClientConnectedEvent) {
            if (!guest) {
                numPlayers++;
                if (numPlayers > 1) {
                    startBtn.setEnabled(true);
                }
                label.setText("NUMERO DE JUGADORES CONECTADOS: " + numPlayers);
                this.revalidate();
                this.repaint();
            }
        } else if (event instanceof StartGameEvent) {
            onlineView.startGame();
        }
    }
}
