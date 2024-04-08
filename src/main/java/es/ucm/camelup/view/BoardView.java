package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.Tile;
import es.ucm.camelup.logic.gameObjects.structures.CamelStack;
import es.ucm.camelup.properties.GameProperties;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

import static es.ucm.camelup.properties.GameProperties.*;

public class BoardView extends JPanel {
    Integer currentPage;
    //Ahora el board es un JLayeredPane donde vamos a ir agregando paneles en diferentes alturas.s
    JLayeredPane board;
    JPanel bottomBar; // tiene las flechitas y panel de camellos movidos
    JButton moveLeftBtn;
    JButton moveRightBtn;
    Game game;
    /**
     * Representa la vista del tablero
     */
    public BoardView(Game game) {
        super(new BorderLayout());
        this.game = game;
        init();
    }

    private void init() {
        initBoard();
        initBottomBar();
        displayCells();
        addCamelsRemainingToMove();
        addRoundCounter();
        addMoveBtns();
    }

    private void initBottomBar() {
        this.bottomBar = new JPanel(new BorderLayout());
        this.add(bottomBar, BorderLayout.SOUTH);
    }

    private void initBoard() {
        this.currentPage = 0;
        this.board = new JLayeredPane();
        this.add(board, BorderLayout.CENTER);
    }

    public void repaintView() {
        // Repinta el tablero actualizado según su estado
        displayCells();
        validateButtons();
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
            Color colorCelda = Color.ORANGE;
            
            Tile tile = game.tileInPosition((currentPage * NUM_CELLS_PAGE) + i);
            
            if(tile != null) {
            	if(tile.ahead) {
            		colorCelda = Color.GREEN;
            	}
            	else {
            		colorCelda = Color.RED;
            	}
            	JLabel labelPlayer = new JLabel(tile.player.getAlias());
            	cell.add(labelPlayer);
            }
            
            cell.setBackground(colorCelda);
        	cell.setBounds(i* GameProperties.CELL_SIZE +  hueco * (i + 1) , GameProperties.CELL_SIZE - 30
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
    
    private void addRoundCounter() {
        RondaView rondaView = new RondaView();
        game.subscribe(rondaView);
        this.add(rondaView,BorderLayout.NORTH);
    }
    
    private void addCamelsRemainingToMove() {
        JPanel container = new JPanel(new FlowLayout(FlowLayout.LEFT));
        for(int i = 0; i < DEFAULT_CAMELS.length; i++) {
    		CirculosView camello = new CirculosView(DEFAULT_CAMELS[i], true, 75);
			game.subscribe(camello); // para quitar color al moverlos o colorear al acabar ronda
            camello.setBackground(new Color(250,235,190));
			//camello.setBounds(50 + i * 75,300,75,75);
            camello.setPreferredSize(new Dimension(75, 75));
            container.add(camello);
    	}
        bottomBar.add(container, BorderLayout.WEST);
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
        bottomBar.add(container, BorderLayout.EAST);
    }

    private void validateButtons() {
        // Evita ir a paginas inexistentes
        moveLeftBtn.setEnabled(currentPage > 0);
        moveRightBtn.setEnabled(currentPage < NUM_PAGES - 1);
    }

    /**
     * Dibuja los camellos sobre el tablero,
     * teniendo en cuenta el efecto de apilar
     */
    private void addCamels() {
        Map<Integer, CamelStack> camellos = game.getCamels();

        for (Map.Entry<Integer, CamelStack> entry : camellos.entrySet()) {
            if (isInCurrentPage(entry.getKey())) {
                // si la posición está en la parte mostrada
                paintCamelStack(entry.getValue());
    		}
    	}
    }

    private void paintCamelStack(CamelStack stack) {
        int height = 0;
        // Recorriendo la pila de base a cúspide
        for (Camel c: stack) {
            CamelView camelView = new CamelView(c, height);
            board.add(camelView);
            board.setLayer(camelView, height + 1);
            height++;
        }
    }

    private boolean isInCurrentPage(int position) {
        return (position / NUM_CELLS_PAGE) == currentPage;
    }

}
