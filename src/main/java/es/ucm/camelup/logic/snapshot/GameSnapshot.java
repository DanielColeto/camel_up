package es.ucm.camelup.logic.snapshot;

public class GameSnapshot {
    // contiene la partida guardad
    public int currStage;
    public String gameAlias; // nombre de la partida
    public long timestamp;
    public PlayersSnapshot playersSnapshot;
    public CamelsSnapshot camelsSnapshot;
    public BetsSnapshot betsSnapshot;
    public TilesSnapshot tilesSnapshot;
}
