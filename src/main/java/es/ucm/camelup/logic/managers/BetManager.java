package es.ucm.camelup.logic.managers;

import es.ucm.camelup.logic.events.CorrectBetEvent;
import es.ucm.camelup.logic.events.Event;
import es.ucm.camelup.logic.events.EventListener;
import es.ucm.camelup.logic.events.FailBetEvent;
import es.ucm.camelup.logic.gameObjects.Bet;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import es.ucm.camelup.logic.snapshot.BetsSnapshot;
import es.ucm.camelup.logic.snapshot.Snapshotable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static es.ucm.camelup.properties.GameProperties.MAX_ROUND_BETS_CAMEL;

public class BetManager implements Snapshotable<BetsSnapshot> {
    /**
     * Clase encargada de gestionar las apuestas
     * (por etapa, por partida)
     */
	private static final Integer[] GAME_PRIZES = {8, 5, 3, 2};
	private static final Integer[] ROUND_PRIZES = {5, 3, 2};
    private static final Integer RUNNER_UP_ROUND_PRIZE = 1;
    private static final Integer BET_FAIL_FINE = 1; // multa fallo apuesta ronda
	private Map<CamelColor, List<Bet>> gameBets;
    private Map<CamelColor, List<Bet>> roundBets;
    List<EventListener> observadores = new ArrayList<>();
    public BetManager() {
        this.gameBets = new HashMap<>();
        this.roundBets = new HashMap<>();
    }

    public void subscribe(EventListener el) {
        if (!observadores.contains(el))
            observadores.add(el);
    }

    public void notifyObservers(Event ev) {
        for (EventListener el: observadores) {
            el.update(ev);
        }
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
        for (CamelColor key : gameBets.keySet()) {
            if (key == winner || key == loser) {
                boolean isWinnerCamel = (key == winner);
                int i = 0;
                for (Bet b : gameBets.get(key)) {
                    if (b.forWin == isWinnerCamel) {
                        if (i < GAME_PRIZES.length) {
                            notifyObservers(new CorrectBetEvent(b.playerId, GAME_PRIZES[i]));
                        } else {
                            notifyObservers(new CorrectBetEvent(b.playerId, 1));
                        }
                        i++;
                    } else {
                        notifyObservers(new FailBetEvent(b.playerId, BET_FAIL_FINE));
                    }
                }
            } else {
                for (Bet b : gameBets.get(key)) {
                    notifyObservers(new FailBetEvent(b.playerId, BET_FAIL_FINE));
                }
            }
        }
    }

    /**
     * Vacía las apuestas por ronda
     */
    public void clearRoundBets() {
        roundBets.clear();
    }


    public boolean placeRoundBet(Bet bet) {
        CamelColor color = bet.camelColor;
        if (roundBets.containsKey(color) && roundBets.get(color).size() >= MAX_ROUND_BETS_CAMEL) {
            // Se ha alcanzado el límite de apuestas para este camello en esta ronda
            return false;
        }

        // Añade la apuesta a la lista de apuestas por ronda
        List<Bet> bets = roundBets.getOrDefault(color, new ArrayList<>());
        bets.add(bet);
        roundBets.put(color, bets);
        
        return true;
    }
	
    public void checkRoundBets(CamelColor winner, CamelColor runnerUp) {
        for (CamelColor key : roundBets.keySet()) {
            if (key == winner) {
                // si ha quedado primero
                int i = 0;
                for (Bet b : roundBets.get(key)) {
                    if (i < ROUND_PRIZES.length)
                        notifyObservers(new CorrectBetEvent(b.playerId, ROUND_PRIZES[i]));
                    else {
                        notifyObservers(new CorrectBetEvent(b.playerId, 1));
                    }
                    i++;
                }
            } else if (key == runnerUp) {
                // si ha quedado segundo
                for (Bet b : roundBets.get(key)) {
                    notifyObservers(new CorrectBetEvent(b.playerId, RUNNER_UP_ROUND_PRIZE));
                }
            } else {
                for (Bet b : roundBets.get(key)) {
                    notifyObservers(new FailBetEvent(b.playerId, BET_FAIL_FINE));
                }
            }
        }
    }

    @Override
    public BetsSnapshot getSnapshot() {
        BetsSnapshot betsSnapshot = new BetsSnapshot();
        betsSnapshot.gameBets = gameBets;
        betsSnapshot.roundBets = roundBets;

        return betsSnapshot;
    }

    @Override
    public void setFromSnapshot(BetsSnapshot snapshot) {
        gameBets = snapshot.gameBets;
        roundBets = snapshot.roundBets;
    }
}