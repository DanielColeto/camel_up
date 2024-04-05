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
    private Map<CamelColor, List<Bet>> roundBets;
    private CamelManager camelManager;
    private PlayerManager playerManager;
    public BetManager(CamelManager camelManager, PlayerManager playerManager) {
        this.camelManager = camelManager;
        this.playerManager = playerManager;
        this.gameBets = new HashMap<>();
        this.roundBets = new HashMap<>();
    }

    /**
     * Apuesta por partida
     */
    public boolean placeGameBet(CamelColor color, boolean forWin) {
        Player player = playerManager.getCurrPlayer();
        Bet bet = new Bet(forWin, player);
        return addBet(gameBets, color, bet);
    }

    public boolean placeRoundBet(CamelColor color, boolean forWin) {
        Player player = playerManager.getCurrPlayer();
        Bet bet = new Bet(forWin, player);
        return addBet(roundBets, color, bet);
    }

    private boolean addBet(Map<CamelColor, List<Bet>> betMap, CamelColor color, Bet bet) {
        if (betMap.containsKey(color)) {
            if (betMap.get(color).contains(bet)) {
                return false; // El jugador ya apostó por este camello
            } else {
                betMap.get(color).add(bet); // Insertamos al final de la lista
            }
        } else {
            List<Bet> bets = new ArrayList<>();
            bets.add(bet);
            betMap.put(color, bets);
        }
        return true;
    }

    public void checkGameBets(CamelColor winner, CamelColor loser) {
        checkBets(gameBets, winner, loser, GAME_PRIZES);
    }

    public void checkRoundBets(CamelColor winner, CamelColor loser) {
        checkBets(roundBets, winner, loser, ROUND_PRIZES);
    }

    private void checkBets(Map<CamelColor, List<Bet>> betMap, CamelColor winner, CamelColor loser, Integer[] prizes) {
        for (CamelColor key : betMap.keySet()) {
            boolean isWinnerCamel = (key == winner);
            int i = 0;
            for (Bet b : betMap.get(key)) {
                if (b.forWin == isWinnerCamel) {
                    if (i < prizes.length) {
                        b.player.addMoney(prizes[i]);
                    } else {
                        b.player.addMoney(1);
                    }
                    i++;
                } else {
                    b.player.subtractMoney(1);
                }
            }
        }
    }
}
