package es.ucm.camelup.logic.gameObjects;

public class Player {
    /**
     * Clase que representa el jugador
     */
	private Integer tilePosition = -1; // si es -1 - no ha colocado losetas
    private Integer money = 0;
    private String alias;
    private String playerId; // mezcla de alias y order;

    private Integer order; // cual va en la lista de turnos (para el avatar)
    private boolean esBot;
    public Player(String alias, boolean esBot, int order) {
        this.alias = alias;
        this.esBot = esBot;
        this.order = order;
        // Para poder sacar el alias del id
        this.playerId = alias + "#" + order;
    }
    public void addMoney(Integer cash) {
        this.money += cash;
    }
    public void subtractMoney(Integer cash) {
        this.money -= cash;
    }
    public Integer getMoney() {
        return money;
    }
    public String getAlias() {return alias;}
    public Boolean placedTile() {
        return !tilePosition.equals(-1);
    }
    public Integer getTilePosition() {
        return tilePosition;
    }
    public void setTilePosition(Integer tilePosition) {
        this.tilePosition = tilePosition;
    }
    public Integer getOrder() {
        return order;
    }

    public String getPlayerId() {
        return playerId;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }

        if (obj.getClass() != this.getClass()) {
            return false;
        }

        // por si hay dos que se llaman igual
        return this.playerId.equals(((Player) obj).playerId);
    }
    
    public boolean isBot() {
    	return this.esBot;
    }
}
