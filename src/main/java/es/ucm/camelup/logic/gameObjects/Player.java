package es.ucm.camelup.logic.gameObjects;

public class Player {
    /**
     * Clase que representa el jugador
     */
	private boolean tilePlaced = false;
    private Integer money = 0;
    private String alias;
    public Player(String alias) {
        this.alias = alias;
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
    public boolean getPlacedTile() {
    	return tilePlaced;
    }
    public void setTilePlaced(boolean tilePlaced) {
    	this.tilePlaced = tilePlaced;
    }
}
