package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.enums.*;
import es.ucm.camelup.logic.gameObjects.structures.CamelStack;
import es.ucm.camelup.properties.GameProperties;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;

import static es.ucm.camelup.properties.GameProperties.FONT_FAMILY;
import static es.ucm.camelup.properties.GameProperties.NUM_CELLS_PAGE;
import static es.ucm.camelup.properties.GameProperties.NUM_PAGES;

public class BoardView extends JPanel {
	
	private static final CamelColor [] ORDEN_CAMELLOS = {CamelColor.BLUE, CamelColor.GREEN, CamelColor.PURPLE, CamelColor.RED, CamelColor.WHITE};
    Integer currentPage;
    //Ahora el board es un JLayeredPane donde vamos a ir agregando paneles en diferentes alturas.s
    JLayeredPane board;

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
        displayCells();
        addMoveBtns();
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
        this.addRoundCounter();
        this.addCamelsRemainingToMove();
        
        // Volvemos a pintar el tablero
        board.revalidate();
        board.repaint();
    }
    
    private void addRoundCounter() {
    	//Definimos el panel dónde va el texto
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0,0,0,0));
        panel.setBounds(GameProperties.dim.width / 2 - 50,0,100,100);
        
        //Definimos el texto y su tipo de letra y tamaño
        JLabel rondaLabel = new JLabel("RONDA  " + game.getCurrentStage());
        
        rondaLabel.setPreferredSize(new Dimension(20, 10));
        rondaLabel.setFont(new Font(FONT_FAMILY, Font.TYPE1_FONT, 17));

        //Añadimos al panel particular y al panel general.        
        panel.add(rondaLabel, BorderLayout.CENTER);
        board.add(panel,JLayeredPane.DEFAULT_LAYER);
    }
    
    private void addCamelsRemainingToMove() {
    	List<CamelColor> lista_colores_sin_mover = game.remainingColorCamelsToMove();
    	
    	for(int i = 0; i < ORDEN_CAMELLOS.length; i++) {
    		boolean filled = false;
    		if(lista_colores_sin_mover.contains(ORDEN_CAMELLOS[i])) {
    			filled = true;
    			
    		}
    		CirculosView camello = new CirculosView(ORDEN_CAMELLOS[i], filled, 75);
			camello.setBackground(new Color(250,235,190));
			camello.setBounds(50 + i * 75,300,75,75);
			board.add(camello, JLayeredPane.PALETTE_LAYER);
    	}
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
