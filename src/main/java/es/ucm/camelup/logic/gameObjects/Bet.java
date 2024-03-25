package es.ucm.camelup.logic.gameObjects;

public class Bet {
    public boolean forWin;
    public Player player;

    public Bet(boolean forWin, Player player) {
        this.forWin = forWin;
        this.player = player;
    }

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
