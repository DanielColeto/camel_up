package es.ucm.camelup.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static es.ucm.camelup.properties.GameProperties.NUM_CELLS_PAGE;
import static es.ucm.camelup.properties.GameProperties.NUM_PAGES;

public class BoardView extends JPanel {
    Integer currentPage;

    JPanel board;

    JButton moveLeftBtn;
    JButton moveRightBtn;
    /**
     * Representa la vista del tablero
     */
    public BoardView() {
        super(new BorderLayout());
        init();
    }

    private void init() {
        initBoard();
        displayCells();
        addMoveBtns();
    }

    private void initBoard() {
        this.currentPage = 0;
        this.board = new JPanel();
        this.add(board, BorderLayout.CENTER);
    }

    private void displayCells() {
        // Dibuja el tablero
        // Eliminamos celdas(si tiene)
        board.removeAll();

        // Para que las celdan se añadan en fila
        board.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        int cellSize = (dim.width / NUM_CELLS_PAGE) - 5;
        for (int i = 1; i <= NUM_CELLS_PAGE; i++) {
            JPanel cell = new JPanel();
            cell.setBackground(Color.ORANGE);
            cell.add(new JLabel(String.valueOf((currentPage * NUM_CELLS_PAGE) + i)));
            cell.setBorder(BorderFactory.createLineBorder(Color.black));
            cell.setPreferredSize(new Dimension(cellSize, cellSize/2));
            board.add(cell, gbc);
        }

        // Volvemos a pintar el tablero
        board.revalidate();
        board.repaint();
    }

    private void addMoveBtns() {
        // Añade botones de movimiento
        JPanel container = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        moveLeftBtn = new JButton("<-");
        moveLeftBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Volvemos a la pagina anterior
                currentPage--;
                displayCells();
                // Mira si tiene que deshabilitar algun boton
                validateButtons();
            }
        });

        moveRightBtn = new JButton("->");
        moveRightBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Avanzamos pagina
                currentPage++;
                displayCells();
                // Mira si tiene que deshabilitar algun boton
                validateButtons();
            }
        });

        // Evita ir a paginas inexistentes
        validateButtons();
        container.add(moveLeftBtn);
        container.add(moveRightBtn);
        this.add(container, BorderLayout.SOUTH);
    }

    private void validateButtons() {
        // Evita ir a paginas inexistentes
        moveLeftBtn.setEnabled(currentPage > 0);
        moveRightBtn.setEnabled(currentPage < NUM_PAGES - 1);
    }
}
