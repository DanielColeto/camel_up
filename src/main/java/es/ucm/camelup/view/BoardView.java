package es.ucm.camelup.view;

import es.ucm.camelup.control.GameController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.net.URI;

import static es.ucm.camelup.properties.GameProperties.NUM_CELLS;

public class BoardView extends JPanel {
    /**
     * Representa la vista del tablero
     */
    public BoardView() {
        super(new BorderLayout());
        init();
    }

    private void init() {
        addCells();
        addMoveBtns();
    }

    private void addCells() {
        // Dibuja el tablero
        JPanel board = new JPanel();
        // Para que las celdan se añadan en fila
        board.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        Integer cellSize = 100;
        for (int i = 0; i < NUM_CELLS/2; i++) {
            JPanel cell = new JPanel();
            cell.setBackground(Color.ORANGE);
            cell.add(new JLabel(String.valueOf(i+1)));
            cell.setBorder(BorderFactory.createLineBorder(Color.black));
            cell.setPreferredSize(new Dimension(cellSize, cellSize/2));
            board.add(cell, gbc);
        }

        // Para que se pueda scrollear el tablero
        //JScrollPane scrollPane = new JScrollPane(board);
        //scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        //scrollPane.setBorder(null);

        this.add(board, BorderLayout.CENTER);
    }

    private void addMoveBtns() {
        // Añade botones de movimiento
        JPanel container = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton moveLeftBtn = new JButton("<-");
        moveLeftBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               // empty
            }
        });

        JButton moveRightBtn = new JButton("->");
        moveLeftBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // empty
            }
        });
        container.add(moveLeftBtn);
        container.add(moveRightBtn);
        this.add(container, BorderLayout.SOUTH);
    }
}
