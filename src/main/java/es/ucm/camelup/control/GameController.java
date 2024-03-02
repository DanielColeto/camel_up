package es.ucm.camelup.control;

import es.ucm.camelup.logic.Game;

public class GameController {
    private Game game;
    public void initGame(int nPlayers) {
        // Inicializa el juego
        this.game = new Game(nPlayers);
    }
}
