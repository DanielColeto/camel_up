package es.ucm.camelup.logic.managers;

import es.ucm.camelup.logic.gameObjects.Bet;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import es.ucm.camelup.logic.gameObjects.Player;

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
    public boolean placeGameBet(Bet bet) {
        return addBet(gameBets, bet.camelColor, bet);
    }

    private boolean addBet(Map<CamelColor, List<Bet>> betMap, CamelColor color, Bet bet) {
        if (betMap.containsKey(color)) {
            if (betMap.get(color).contains(bet)) {
                return false; // El jugador ya apostó por este camello
            } else {
                betMap.get(color).add(bet); //Insertamos al final de la lista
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

    /**
     * Vacía las apuestas por ronda
     */
    public void clearRoundBets() {
        roundBets.clear();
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


    public boolean placeRoundBet(Bet bet) {
        CamelColor color = bet.camelColor;

        // Verifica si ya hay tres apuestas para el camello especificado en esta ronda
        if (roundBets.containsKey(color) && roundBets.get(color).size() >= 3) {
            return false; // Se ha alcanzado el límite de apuestas para este camello en esta ronda
        }

        // Añade la apuesta a la lista de apuestas por ronda
        List<Bet> bets = roundBets.getOrDefault(color, new ArrayList<>());
        bets.add(bet);
        roundBets.put(color, bets);
        
        return true;
    }
	
    public void checkRoundBets(CamelColor winner) {
        // Verifica si hay apuestas para el camello ganador en esta ronda
        if (roundBets.containsKey(winner)) {
            // Obtiene la lista de apuestas para el camello ganador
            List<Bet> bets = roundBets.get(winner);
            
            // Calcula el número de apuestas para el camello ganador en esta ronda
            int betCount = bets.size();

            // Calcula los premios en función del número de apuestas
            int[] prizes = {5, 3, 2}; // Premios por orden: 5, 3, 2
            for (int i = 0; i < Math.min(betCount, prizes.length); i++) {
                // Obtiene el jugador que realizó la apuesta en la posición i
                Player player = bets.get(i).player;
                
                // Otorga el premio al jugador
                player.addMoney(prizes[i]);
            }
        }

}
}