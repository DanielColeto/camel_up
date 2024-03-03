package es.ucm.camelup.view;

import es.ucm.camelup.control.GameController;

import javax.swing.*;
import java.awt.*;
import static es.ucm.camelup.properties.GameProperties.NUM_CELLS;

public class BoardView extends JPanel {
    /**
     * Representa la vista del tablero
     */
    GameController gameController;
    public BoardView(GameController gameController) {
        super(new BorderLayout());
        this.gameController = gameController;
        init();
    }

    private void init() {
        addBoard();
    }

    private void addBoard() {
        // Dibuja el tablero
        JPanel container = new JPanel();
        // Para que las celdan se añadan en fila
        container.setLayout(new FlowLayout());
        Integer cellSize = 100;
        for (int i = 0; i < NUM_CELLS; i++) {
            JPanel cell = new JPanel();
            cell.setBackground(Color.ORANGE);
            cell.add(new JLabel(String.valueOf(i+1)));
            cell.setBorder(BorderFactory.createLineBorder(Color.black));
            cell.setPreferredSize(new Dimension(cellSize, cellSize/2));
            container.add(cell);
        }
        // Para que se pueda scrollear el tablero
        JScrollPane scrollPane = new JScrollPane(container);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        this.add(scrollPane, BorderLayout.CENTER);
    }
}
