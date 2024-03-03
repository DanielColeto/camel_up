package es.ucm.camelup.view;

import es.ucm.camelup.control.GameController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.net.URI;

import static es.ucm.camelup.properties.GameProperties.DEF_PLAYER_COUNT;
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
        JButton reglas = new JButton("Reglas");
        reglas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Desktop.getDesktop().browse(URI.create("https://github.com/UCM-FDI-DISIA/project-camelup_gp/wiki/Reglas-Originales"));
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        this.add(reglas, BorderLayout.NORTH);
        addBoard();
    }

    private void addBoard() {
        // Dibuja el tablero
        JPanel board = new JPanel();
        // Para que las celdan se añadan en fila
        board.setLayout(new FlowLayout());
        Integer cellSize = 300;
        for (int i = 0; i < NUM_CELLS; i++) {
            JPanel cell = new JPanel();
            cell.setBackground(Color.ORANGE);
            cell.add(new JLabel(String.valueOf(i+1)));
            cell.setBorder(BorderFactory.createLineBorder(Color.black));
            cell.setPreferredSize(new Dimension(cellSize, cellSize/2));
            board.add(cell);
        }
        // Para que se pueda scrollear el tablero
        JScrollPane scrollPane = new JScrollPane(board);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        int cellsPerPage = (int) Math.round(dim.getWidth()) / cellSize;
        scrollPane.setPreferredSize(new Dimension(cellsPerPage * cellSize + 30, cellSize/2 + 30));
        JPanel container = new JPanel();
        container.add(scrollPane);
        this.add(container, BorderLayout.CENTER);
    }
}
