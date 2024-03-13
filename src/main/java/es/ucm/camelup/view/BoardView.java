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
        int adicional = GameProperties.dim.width - (GameProperties.CELL_SIZE * 8);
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
    	
        
    	int altura;
        if(currentPage < NUM_PAGES - 1) {
            /*De momento esta añadido el int de altura. En el futuro cuando recorramos la lista
        	de camellos, pillamos la altura de cada camello y lo reemplazamos para setlayer, para el
        	constructor no hace falta porque el camello ya está creado.
        	*/
        	altura = 0;
        	CamelView camello1 = new CamelView(new Camel(CamelColor.GREEN, altura, 0));
            board.add(camello1);
            board.setLayer(camello1, altura + 1);
            
            
            altura = 1;
            CamelView camello2 = new CamelView(new Camel(CamelColor.PURPLE, altura, 0));
            board.add(camello2);
            board.setLayer(camello2,altura + 1);
            
            /*
            altura = 0;
            CamelView camello3 = new CamelView(new Camel(CamelColor.WHITE,altura, 1));
            board.add(camello3);
            board.setLayer(camello3,altura + 1);
            
            
            
            altura = 1;
            CamelView camello4 = new CamelView(new Camel(CamelColor.RED,altura, 1));
            board.add(camello4);
            board.setLayer(camello4,altura + 1);
            
            
            altura = 2;
            CamelView camello5 = new CamelView(new Camel(CamelColor.BLUE, altura, 1));
            board.add(camello5);
            board.setLayer(camello5,altura + 1);
            */
            
            
        }
        else {
        	
			altura = 0;
			CamelView camello3 = new CamelView(new Camel(CamelColor.WHITE,altura, 9));
			board.add(camello3);
			board.setLayer(camello3,altura + 1);
            
			 altura = 1;
			 CamelView camello4 = new CamelView(new Camel(CamelColor.RED,altura, 9));
			 board.add(camello4);
			 board.setLayer(camello4,altura + 1);
			 
			 
			 altura = 2;
			 CamelView camello5 = new CamelView(new Camel(CamelColor.BLUE, altura, 9));
			 board.add(camello5);
			 board.setLayer(camello5,altura + 1);
        }
        	
    }

}
