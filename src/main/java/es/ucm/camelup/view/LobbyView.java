package es.ucm.camelup.view;

import es.ucm.camelup.logic.events.Event;
import es.ucm.camelup.logic.events.EventListener;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.multiplayer.events.NewClientConnectedEvent;
import es.ucm.camelup.multiplayer.events.PlayerExitedEvent;
import es.ucm.camelup.multiplayer.events.StartGameEvent;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import static es.ucm.camelup.properties.GameProperties.*;

public class LobbyView extends JPanel implements EventListener {
    private JLabel label;
    private JButton startBtn;
    private OnlineView onlineView; // para empezar la partida
    int numPlayers = 0;
    boolean guest = false;
    boolean showExitMsg = true;

    List<String> playerAliases = new ArrayList<>();
    List<String> playerNetworkIds = new ArrayList<>();

    public LobbyView(OnlineView onlineView, boolean guest, String serverIp) {
        super(new BorderLayout());
        this.setOpaque(false);
        this.onlineView = onlineView;
        this.guest = guest;
        init(serverIp);
    }
    private void init(String serverIp) {
        JTextField serverLbl = new JTextField("IP SERVER: " + serverIp);
        serverLbl.setEditable(false);
        serverLbl.setBackground(null);
        serverLbl.setBorder(null);
        serverLbl.setOpaque(false);
        serverLbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 20));
        this.add(serverLbl, BorderLayout.NORTH);

        label = new JLabel("JUGADORES CONECTADOS: 0");
        label.setOpaque(false);
        label.setFont(new Font(FONT_FAMILY, Font.PLAIN, 16));
        this.add(label, BorderLayout.CENTER);
        
        startBtn = new JButton("Start");
        startBtn.setBackground(LIGHT_ORANGE);
        startBtn.setEnabled(false);
        
        if (guest) {
            label.setText("ESPERANDO QUE EL PROPIETARIO EMPIECE");
            startBtn.hide();
        }
        startBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onlineView.serverStartGame(getPlayerList());
            }
        });

        this.add(startBtn, BorderLayout.SOUTH);
        this.revalidate();
        this.repaint();
    }

    @Override
    public void update(Event event) {
        if (event instanceof NewClientConnectedEvent ev) {
            if (!guest) {
                numPlayers++;
                playerAliases.add(ev.playerAlias);
                playerNetworkIds.add(ev.networkId);
                if (numPlayers > 1) {
                    startBtn.setEnabled(true);
                }
                label.setText("JUGADORES CONECTADOS: " + numPlayers);
                this.revalidate();
                this.repaint();
            }
        } else if (event instanceof StartGameEvent ev) {
            showExitMsg = false;
            onlineView.startGame(ev.players, ev.seed);
        } else if (event instanceof PlayerExitedEvent ev) {
            if (showExitMsg) {
                showExitMsg = false;
                onlineView.playerExited(ev);
            }
        }
    }

    private List<Player> getPlayerList() {
        List<Player> result = new ArrayList<>();
        int i = 0;
        for (String alias: playerAliases) {
            result.add(new Player(alias, i + 1, playerNetworkIds.get(i)));
            i++;
        }

        return result;
    }
}
