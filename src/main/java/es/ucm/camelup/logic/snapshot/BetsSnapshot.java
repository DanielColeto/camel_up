package es.ucm.camelup.logic.snapshot;

import es.ucm.camelup.logic.gameObjects.Bet;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

import java.util.List;
import java.util.Map;

public class BetsSnapshot {
    public Map<CamelColor, List<Bet>> gameBets;
    public Map<CamelColor, List<Bet>> roundBets;
}
