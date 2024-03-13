package es.ucm.camelup.view;

import javax.swing.*;

import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import es.ucm.camelup.properties.GameProperties;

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
        //Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        //Tamaño de las celdas.
        //int cellSize = (dim.width / NUM_CELLS_PAGE) - 5;
        //Espacio que queda
        int adicional = GameProperties.dim.width - (GameProperties.CELL_SIZE * NUM_CELLS_PAGE);
        //Hueco entre celdas
        int hueco = (adicional / 7) - 1;

        for (int i = 0; i < NUM_CELLS_PAGE; i++) {
            
            JPanel cell = new JPanel();
            cell.setBackground(Color.ORANGE);
        	cell.setBounds(i* GameProperties.CELL_SIZE +  hueco * (i + 1) , GameProperties.CELL_SIZE 
        			,GameProperties.CELL_SIZE, GameProperties.CELL_SIZE / 2);
        	
            //Se crea el label que indicará el número de la casilla.
        	JLabel label = new JLabel(String.valueOf((currentPage * NUM_CELLS_PAGE) + (i + 1)));
        	//Se ajusta para que el Label esté abajo de la casilla y los camellos no tapen el número.
        	label.setBorder(BorderFactory.createEmptyBorder(60, 10, 10, 10));
            cell.add(label);
         
            cell.setBorder(BorderFactory.createLineBorder(Color.black));    
            //Se añade cada celda al JLayeredPane en la Default_Layer
            board.add(cell, JLayeredPane.DEFAULT_LAYER);
            board.setLayer(cell, 0);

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
    	/*
    	 * En un futuro esto no se crea aquí sino que es parte de la estructura de datos del juego.*/
    	Camel [] camellos = new Camel[5];
    	camellos[0] = new Camel(CamelColor.GREEN, 0, 0);
    	camellos[1] = new Camel(CamelColor.PURPLE, 1, 0);
    	camellos[2] = new Camel(CamelColor.WHITE,0, 4);
    	camellos[3] = new Camel(CamelColor.RED,1, 4);
    	camellos[4] =new Camel(CamelColor.BLUE, 0, 15);
    	
    	
    	for(Camel c: camellos) {
    		if (c.isInCurrentPage(currentPage)) {
    			CamelView camelView = new CamelView(c);
    			board.add(camelView);
    			board.setLayer(camelView, c.getAltura() + 1);
    		}
    	}
    }

}
