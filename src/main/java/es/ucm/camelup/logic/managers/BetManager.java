package es.ucm.camelup.logic.managers;

public class BetManager {
    /**
     * Clase encargada de gestionar las apuestas
     * (por etapa, por partida)
     */
    private CamelManager camelManager;
    private PlayerManager playerManager;
    public BetManager(CamelManager camelManager, PlayerManager playerManager) {
        this.camelManager = camelManager;
        this.playerManager = playerManager;
    }
}
