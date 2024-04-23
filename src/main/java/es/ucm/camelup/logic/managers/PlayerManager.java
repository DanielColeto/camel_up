package es.ucm.camelup.logic.managers;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.events.*;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.Bot;
import es.ucm.camelup.logic.snapshot.PlayersSnapshot;
import es.ucm.camelup.logic.snapshot.Snapshotable;

import java.util.ArrayList;
import java.util.List;

public class PlayerManager implements Snapshotable<PlayersSnapshot>, EventListener {
    /**
     * Clase encargada de gestionar las operaciones con los jugadores
     * (turnos, monedas)
     */

    private List<Player> players;
    private Integer curentPlayer;

    public PlayerManager(List<Player> jugadores) {
        this.players = jugadores;
        this.curentPlayer = 0;
    }

    /**
     * Inicializa la lista de jugadores
     * @param playerCount numero de jugadores
     */
    /*
    private void init(Integer playerCount) {
        for (int i = 0; i < playerCount; i++) {
            players.add(new Player("JUGADOR " + (i + 1)));
        }
        // fixme decide who is first ... no hace falta
        
    }
    */
    public Integer getTurno() {
    	return this.curentPlayer;
    }

    public Player getCurrPlayer() {
        return players.get(curentPlayer);
    }
    
    public Integer accionBot(Game game) {
    	Bot jugador_bot = (Bot)getCurrPlayer();
    	if(jugador_bot.isBot()) {
    		return jugador_bot.selectAccion(game);
    	}
    	else {
    		return null;
    	}
    }
    
    /**
     * Busca el jugador por su identificador unico
     * @param playerId
     * @return el jugador o null si no se encontro
     */
    public Player getPlayerById(String playerId) {
        Player player = null;
        int i = 0;
        while (i < players.size()) {
            if (players.get(i).getPlayerId().equals(playerId)) {
                player = players.get(i);
            }
            i++;
        }

        return player;
    }
    /**
     * Cambia el turno al siguiente jugador
     */
    public void nextPlayer() {
        curentPlayer = (curentPlayer + 1) % players.size();
    }
    
    //Añade la moneda que recibes al tirar el dado(NO SE DONDE QUEDA MEJOR PONER LA FUNCION)
    public void rollMoney() {
    	players.get(curentPlayer).addMoney(1);
    	//CAMBIAR EL 1 POR CONSTANTE (NO SE DONDE QUEDA MEJOR PONER LA CONSTANTE)
    }
    
    public List<Player> getPlayers() {
    	return players;
    }
    
    public List<Player> getWinner(){
    	List<Player> res = new ArrayList();
    	Integer max = 0;
    	for(Player p: this.players) {
    		if (p.getMoney() > max) {
    			max = p.getMoney();
    		}
    	}
    	for(Player p: this.players) {
    		if (p.getMoney() == max) {
    			res.add(p);
    		}
    	}
    	return res;
    }

    @Override
    public PlayersSnapshot getSnapshot() {
        PlayersSnapshot snapshot = new PlayersSnapshot();
        snapshot.curentPlayer = curentPlayer;
        snapshot.players = players;
        return snapshot;
    }

    @Override
    public void setFromSnapshot(PlayersSnapshot snapshot) {
        curentPlayer = snapshot.curentPlayer;
        players = snapshot.players;
    }

    @Override
    public void update(Event event) {
        if (event instanceof FailBetEvent ev) {
            getPlayerById(ev.playerId).subtractMoney(ev.fine);
        } else if (event instanceof CorrectBetEvent ev) {
            getPlayerById(ev.playerId).addMoney(ev.reward);
        } else if (event instanceof TilePressedEvent ev) {
            getPlayerById(ev.playerId).addMoney(ev.reward);
        }
    }
}
