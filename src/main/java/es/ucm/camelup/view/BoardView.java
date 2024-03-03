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
    GameController gameController;
    public BoardView(GameController gameController) {
        super(new BorderLayout());
        this.gameController = gameController;
        init();
    }

    private void init() {
        addBoard();
        addActionsPane();
        addMenuBar();
    }

    private void addBoard() {
        // Dibuja el tablero
        JPanel board = new JPanel();
        // Para que las celdan se añadan en fila
        board.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        Integer cellSize = 300;
        for (int i = 0; i < NUM_CELLS; i++) {
            JPanel cell = new JPanel();
            cell.setBackground(Color.ORANGE);
            cell.add(new JLabel(String.valueOf(i+1)));
            cell.setBorder(BorderFactory.createLineBorder(Color.black));
            cell.setPreferredSize(new Dimension(cellSize, cellSize/2));
            board.add(cell, gbc);
        }
        // Para que se pueda scrollear el tablero
        JScrollPane scrollPane = new JScrollPane(board);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBorder(null);

        this.add(scrollPane, BorderLayout.CENTER);
    }

    private void addMenuBar() {
        // Añade la barra superior
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton rulesBtn = new JButton("Reglas");
        rulesBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Desktop.getDesktop().browse(URI.create("https://github.com/UCM-FDI-DISIA/project-camelup_gp/wiki/Reglas-Originales"));
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        JButton exitBtn = new JButton("Salir");
        exitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Salimos del juego
                System.exit(0);
            }
        });
        toolbar.add(rulesBtn);
        toolbar.add(exitBtn);
        this.add(toolbar, BorderLayout.NORTH);
    }

    private void addActionsPane() {
        // Añade la vista de acciones por debajo del tablero
        JPanel actionsPanel = new JPanel();
        actionsPanel.setPreferredSize(new Dimension(500, 300));

        this.add(actionsPanel, BorderLayout.SOUTH);
    }
}
