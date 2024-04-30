package es.ucm.camelup.logic.gameObjects;

import java.io.Serializable;

public class Player implements Serializable {
    /**
     * Clase que representa el jugador
     */
	private Integer tilePosition = -1; // si es -1 - no ha colocado losetas
    private Integer money = 0;
    private String alias;
    private String playerId; // mezcla de alias y order;

    private Integer order; // cual va en la lista de turnos (para el avatar)
    private String networkIdentifier; // para diferenciar entre sockets
    public Player(String alias, int order) {
        this(alias, order, null);
    }

    public Player(String alias, int order, String networkIdentifier) {
        this.alias = alias;
        this.order = order;
        // Para poder sacar el alias del id
        this.playerId = alias + "#" + order;
        this.networkIdentifier = networkIdentifier;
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

    public String getNetworkIdentifier() {
        return networkIdentifier;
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
    	return (this instanceof Bot);
    }
}
