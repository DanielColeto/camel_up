package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Tile;
import es.ucm.camelup.properties.GameProperties;

import javax.swing.*;
import java.awt.*;

public class CellView extends JPanel {
    Tile tile;
    int position;
    int panelHeight = GameProperties.CELL_SIZE / 2; // la altura no cambia
    public CellView(Tile tile, int position) {
        this.tile = tile;
        this.position = position;
        init();
    }
    private void init() {
        Color colorCelda = Color.ORANGE;
        if(tile != null) {
            if(tile.ahead) {
                colorCelda = Color.GREEN;
            }
            else {
                colorCelda = Color.RED;
            }
            // Sacamos alias del id
            String alias = tile.playerId.substring(0, tile.playerId.lastIndexOf('#'));
            JLabel labelPlayer = new JLabel(alias);
            this.add(labelPlayer);
        }

        this.setBackground(colorCelda);
        // i * GameProperties.CELL_SIZE +  hueco * (i + 1)
        //this.setBounds(0 , GameProperties.CELL_SIZE - 30, GameProperties.CELL_SIZE, GameProperties.CELL_SIZE / 2);
        //Se crea el label que indicará el número de la casilla.
        JLabel label = new JLabel(String.valueOf(position));
        //Se ajusta para que el Label esté abajo de la casilla y los camellos no tapen el número.
        label.setBorder(BorderFactory.createEmptyBorder(60, 10, 10, 10));
        this.add(label);

        this.setBorder(BorderFactory.createLineBorder(Color.black));
    }

    public void resizeCell(int parWidth, int parHeight) {
        this.setBounds(0, parHeight - panelHeight, parWidth, panelHeight);
    }
}
