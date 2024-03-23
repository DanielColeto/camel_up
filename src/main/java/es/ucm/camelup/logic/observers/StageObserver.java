package es.ucm.camelup.logic.observers;

import es.ucm.camelup.logic.Game;

/**
 * Se usa para notificar que la etapa ha acabado
 */
public class StageObserver {
    public StageObserver(Game game) {
        this.game = game;
    }
    private Game game;
    public void nextStage() {
        game.nextStage();
    }
}
