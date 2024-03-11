package es.ucm.camelup.view;

import javax.swing.*;

import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static es.ucm.camelup.properties.GameProperties.NUM_CELLS_PAGE;
import static es.ucm.camelup.properties.GameProperties.NUM_PAGES;

public class BoardView extends JPanel {
    Integer currentPage;
    //Ahora el board es un JLayeredPane donde vamos a ir agregando paneles en diferentes alturas.s
    JLayeredPane board;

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
        this.board = new JLayeredPane();
        this.add(board, BorderLayout.CENTER);
        
    }

    private void displayCells() {
        // Dibuja el tablero
        // Eliminamos celdas(si tiene)
        board.removeAll();
        //board.setBackground(new Color(0, 0, 0, 0));  // Fondo del JLayeredPane transparente


        
        
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        int cellSize = (dim.width / NUM_CELLS_PAGE) - 5;
        int adicional = dim.width - (cellSize * 8);
        int hueco = (adicional / 7) - 1;

        for (int i = 0; i < NUM_CELLS_PAGE; i++) {
            
            JPanel cell = new JPanel();
            cell.setBackground(Color.ORANGE);
        	cell.setBounds(i* cellSize +  hueco * (i + 1) , cellSize ,cellSize, cellSize / 2);
            cell.add(new JLabel(String.valueOf((currentPage * NUM_CELLS_PAGE) + (i + 1))));
            cell.setBorder(BorderFactory.createLineBorder(Color.black));    
            board.add(cell, JLayeredPane.DEFAULT_LAYER);
            

        }
        
        
        if(currentPage < NUM_PAGES - 1) {
        CamelPaint camello = new CamelPaint(CamelColor.GREEN);
        camello.setBackground(new Color(0, 0, 0, 0));  // Fondo del CamelPaint transparente
        camello.setBounds(cellSize / 2, cellSize + 30, cellSize, cellSize * 4);
        
        board.add(camello, JLayeredPane.PALETTE_LAYER);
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
