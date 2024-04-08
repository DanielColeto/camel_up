package es.ucm.camelup.logic.gameObjects;

import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

public class Bet {
    public Boolean forWin;
    public CamelColor camelColor;
    public Player player;
    
    
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }

        if (obj.getClass() != this.getClass()) {
            return false;
        }

        // nos da igual si apuesta por ganador o por perdedor
        return this.player.equals(((Bet) obj).player);
    }
}
