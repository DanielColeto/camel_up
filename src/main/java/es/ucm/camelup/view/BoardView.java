package es.ucm.camelup.view;

import javax.swing.*;

import es.ucm.camelup.logic.gameObjects.Camel;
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
        this.add(board);
        
    }

    private void displayCells() {
        // Dibuja el tablero
        // Eliminamos celdas(si tiene)
        board.removeAll();
        // Fondo del JLayeredPane transparente
        board.setBackground(new Color(0, 0, 0, 0));
        //Dimension de la pantalla en la que se está ejecutando el programa
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        //Tamaño de las celdas.
        int cellSize = (dim.width / NUM_CELLS_PAGE) - 5;
        //Espacio que queda
        int adicional = dim.width - (cellSize * 8);
        //Hueco entre celdas
        int hueco = (adicional / 7) - 1;

        for (int i = 0; i < NUM_CELLS_PAGE; i++) {
            
            JPanel cell = new JPanel();
            cell.setBackground(Color.ORANGE);
        	cell.setBounds(i* cellSize +  hueco * (i + 1) , cellSize ,cellSize, cellSize / 2);
            //Se crea el label que indicará el número de la casilla.
        	JLabel label = new JLabel(String.valueOf((currentPage * NUM_CELLS_PAGE) + (i + 1)));
        	//Se ajusta para que el Label esté abajo de la casilla y los camellos no tapen el número.
        	label.setBorder(BorderFactory.createEmptyBorder(60, 10, 10, 10));
            cell.add(label);
         
            cell.setBorder(BorderFactory.createLineBorder(Color.black));    
            //Se añade cada celda al JLayeredPane en la Default_Layer
            board.add(cell, JLayeredPane.DEFAULT_LAYER);
            

        }
        //Pintar los camellos
        this.addCamels();
        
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
    
    //Version prueba, falta desarrollarla .
    private void addCamels() {
    	//Dimension de la pantalla en la que se está ejecutando el programa
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        //Tamaño de las celdas.
        int cellSize = (dim.width / NUM_CELLS_PAGE) - 5;
    	//Se añade el camello al JLayeredPane en Palette_Layer, que se superpone a lo anterior
        //Hay que detallar que el fondo sea transparente, y su posición.
        
        
        if(currentPage < NUM_PAGES - 1) {
            CamelPaint camello = new CamelPaint(new Camel(CamelColor.GREEN));
            camello.setBackground(new Color(0, 0, 0, 0));  // Fondo del CamelPaint transparente
            camello.setBounds(cellSize / 2 - 20, cellSize, cellSize, cellSize * 4);
            board.add(camello, JLayeredPane.PALETTE_LAYER);
            
            //Un nuevo camello para ver dos, aunque esto se cambiara en el futuro
            CamelPaint camello2 = new CamelPaint(new Camel(CamelColor.PURPLE, 1));
            camello2.setBackground(new Color(0, 0, 0, 0));  // Fondo del CamelPaint transparente
            camello2.setBounds(cellSize / 2 - 17, cellSize - 30, cellSize, cellSize * 4);
            board.add(camello2, JLayeredPane.MODAL_LAYER);
        }

    }

}
