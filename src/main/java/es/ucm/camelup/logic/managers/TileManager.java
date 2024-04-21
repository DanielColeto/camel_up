package es.ucm.camelup.logic.managers;

import es.ucm.camelup.logic.events.Event;
import es.ucm.camelup.logic.events.EventListener;
import es.ucm.camelup.logic.events.TilePressedEvent;
import es.ucm.camelup.logic.exceptions.AdjacentTiles;
import es.ucm.camelup.logic.exceptions.PositionAlreadyHasTile;
import es.ucm.camelup.logic.exceptions.TileException;
import es.ucm.camelup.logic.exceptions.TileNotChanged;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.Tile;
import es.ucm.camelup.logic.snapshot.Snapshotable;
import es.ucm.camelup.logic.snapshot.TilesSnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Clase encargada de almacenar las losetas
 */
public class TileManager implements Snapshotable<TilesSnapshot> {
	Map<Integer, Tile> tiles; // diccionario de losetas con clave posición

    List<EventListener> observadores = new ArrayList<>();

    public TileManager() {
        this.tiles = new HashMap<>();
    }

    public void subscribe(EventListener el) {
        if (!observadores.contains(el))
            observadores.add(el);
    }

    public void notifyObservers(Event ev) {
        for (EventListener el: observadores) {
            el.update(ev);
        }
    }

    public void addTile(Tile tile, Player player) throws TileException {
        tile.playerId = player.getPlayerId();

        if (hasAdjacentTiles(tile.position)) {
            throw new AdjacentTiles(getAdjacentTile(tile.position).position);
        }

        if (player.getTilePosition().equals(tile.position)) {
            // la loseta actual está en la posición nueva
            Tile previous = tiles.get(player.getTilePosition());

            if (previous != null && previous.equals(tile)) {
                throw new TileNotChanged(tile.position);
            }
        } else if (tiles.get(tile.position) != null) {
            throw new PositionAlreadyHasTile(tile.position);
        }




        if (player.placedTile()) {
            // elimina la loseta anterior si existia
            tiles.put(player.getTilePosition(), null);
        }

        player.setTilePosition(tile.position);

        tiles.put(tile.position, tile);
    }

    /**
     * Función para determinar si la posición tiene losetas adyacentes
     * @param position la posición que se revisa
     * @return true, si tiene losetas adyacentes
     */
    private boolean hasAdjacentTiles(int position) {
        return getAdjacentTile(position) != null;
    }

    /**
     * Devuelve la loseta adyacente a la posición seleccionada
     * @param position la posición que se analiza
     * @return loseta adyacente
     */
    private Tile getAdjacentTile(int position) {
        if (tiles.get(position - 1) != null) {
            return tiles.get(position - 1); // devuelve anterior
        } else if (tiles.get(position + 1) != null) {
            return tiles.get(position + 1); // devuelve siguiente
        }

        return null;
    }

    public Tile tileInPosition(int posicion) {
    	return tiles.get(posicion);
    }

    public Tile recibirRecompensa(int posicion) {
    	Tile tile = tiles.get(posicion);
        if(tile != null) {
    		//De momento hacemos que añada 1 moneda, da igual el numero de camellos que la pisen.
            notifyObservers(new TilePressedEvent(tile.playerId, 1));
    	}

        return tile;
    }

    @Override
    public TilesSnapshot getSnapshot() {
        TilesSnapshot snapshot = new TilesSnapshot();
        snapshot.tiles = tiles;

        return snapshot;
    }

    @Override
    public void setFromSnapshot(TilesSnapshot snapshot) {
        tiles = snapshot.tiles;
    }
}


