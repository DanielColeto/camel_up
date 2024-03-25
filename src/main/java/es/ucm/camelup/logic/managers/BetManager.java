package es.ucm.camelup.logic.managers;

import es.ucm.camelup.logic.gameObjects.Bet;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BetManager {
    /**
     * Clase encargada de gestionar las apuestas
     * (por etapa, por partida)
     */
	private static final Integer[] GAME_PRIZES = {8, 5, 3, 2};
	private static final Integer[] ROUND_PRIZES = {5, 3, 2};
    private Map<CamelColor, List<Bet>> gameBets;
    private CamelManager camelManager;
    private PlayerManager playerManager;
    public BetManager(CamelManager camelManager, PlayerManager playerManager) {
        this.camelManager = camelManager;
        this.playerManager = playerManager;
        this.gameBets = new HashMap<>();
    }

    /**
     * Apuesta por partida
     */
    public boolean placeGameBet(CamelColor color, boolean forWin) {
        Player player = playerManager.getCurrPlayer();
        Bet bet = new Bet(forWin, player);
        if (gameBets.containsKey(color)) {
            if (gameBets.get(color).contains(bet)) {
                return false; // jugador ya apoosto por este camello
            } else {
                // insertamos al final de la lista
                gameBets.get(color).add(bet);
            }
        } else {
            List<Bet> bets = new ArrayList<>();
            bets.add(bet);
            gameBets.put(color, bets);
        }
        return true;
    }

    /**
     * Apuesta por ronda
     */
    public void placeRoundBet() {

    }
    
    /**Suma el dinero que se obtiene al final de la partida.
    *Para cada Color revisa quién ha apostado por él y le da su dinero
    *correspondiente.
    **/
    public void checkGameBets(CamelColor winner, CamelColor loser) {
    	for(CamelColor key: gameBets.keySet()) {
    		if(key == winner || key == loser) {
    			int i = 0;
                boolean isWinnerCamel = key == winner;
    			for(Bet b: gameBets.get(key)) {
            		if (b.forWin == isWinnerCamel) {
                        if (i < 4) {
                            b.player.addMoney(GAME_PRIZES[i]);
                        } else {
                            b.player.addMoney(1);
                        }
                        i++;
                    } else {
                        b.player.subtractMoney(1);
                    }
            	}
    		}
    		else {
    			for(Bet b: gameBets.get(key)) {
            		b.player.subtractMoney(1);
            	}
    		}
    	}
    }
    
}
