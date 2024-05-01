package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.Tile;
import es.ucm.camelup.logic.gameObjects.structures.CamelStack;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static es.ucm.camelup.properties.GameProperties.NUM_CELLS;
import static es.ucm.camelup.properties.GameProperties.NUM_CELLS_PAGE;

public class BoardView extends JPanel {
    Integer currentPage;
    JPanel board;
    // Cada cell contiene un camello y la casilla
    List<JLayeredPane> cells = new ArrayList<>();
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
    }

    private void initBottomBar() {
        this.bottomBar = new JPanel(new BorderLayout());
        this.bottomBar.setBackground(new Color(251,176,92));
        this.add(bottomBar, BorderLayout.SOUTH);
    }

    private void initBoard() {
        this.currentPage = 0;
        this.board = new JPanel(new GridLayout(2, NUM_CELLS_PAGE));
        this.board.setBackground(new Color(251,176,92));
        this.add(board, BorderLayout.CENTER);
        addLayeredCells();
    }

    public void repaintView() {
        // Repinta el tablero actualizado según su estado
        displayCells();
    }

    private void addLayeredCells() {
        // No se eliminarán del tablero, cada uno se encargará de borrar su contenido
        for (int i = 0; i < NUM_CELLS; i++) {
            JLayeredPane container = new JLayeredPane();
            if (i == 8) { // conexion de la parte de arriba con la parte de abajo
                container.setOpaque(true);
                container.setBorder(BorderFactory.createLineBorder(Color.black));
                container.setBackground(Color.ORANGE);
            }
            cells.add(container);
        }
    }

    private JLayeredPane getCellContainer(int cellPosition) {
        JLayeredPane container = cells.get(cellPosition);
        // al hace removeall la anchura y altura se borran, las guardamos
        int prevWidth = container.getWidth();
        int prevHeight = container.getHeight();
        // borramos la casilla y los camellos
        container.removeAll();

        Tile tile = game.tileInPosition((currentPage * NUM_CELLS_PAGE) + cellPosition);
        CellView cell = new CellView(tile, (currentPage * NUM_CELLS_PAGE) + (cellPosition + 1));
        cell.resizeCell(prevWidth, prevHeight);

        container.add(cell);
        container.setLayer(cell, JLayeredPane.DEFAULT_LAYER);
        // Para redimnesionar al reducir/ampliar la ventana
        container.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                cell.resizeCell(e.getComponent().getWidth(), e.getComponent().getHeight());
            }
            @Override
            public void componentMoved(ComponentEvent e) {
                cell.resizeCell(e.getComponent().getWidth(), e.getComponent().getHeight());
            }
            @Override
            public void componentShown(ComponentEvent e) {
                cell.resizeCell(e.getComponent().getWidth(), e.getComponent().getHeight());
            }
        });

        return container;
    }
    private void displayCells() {
        // Dibuja el tablero

        //Espacio que queda
        //int adicional = GameProperties.dim.width - (GameProperties.CELL_SIZE * NUM_CELLS_PAGE);
        //Hueco entre celdas
        //int hueco = (adicional / 7) - 1;

        // la fila de arriba va de izquierda a derecha
        for (int i = 0; i < NUM_CELLS_PAGE; i++) {
            board.add(getCellContainer(i));
        }
        // la fila de abajo va de derecha a izquierda
        for (int i = NUM_CELLS_PAGE * 2 - 1; i >= NUM_CELLS_PAGE; i--) {
            board.add(getCellContainer(i));
        }
        //Pintar los camellos
        this.addCamels();
        // Volvemos a pintar el tablero
        board.revalidate();
        board.repaint();
    }
    
    private void addCamelsRemainingToMove() {
        JPanel container = new JPanel(new FlowLayout(FlowLayout.LEFT));

        // Añadimos el número de ronda primero
        RondaView rondaView = new RondaView(game.getCurrentStage());
        rondaView.setPreferredSize(new Dimension(250, 100));
        game.subscribe(rondaView);
        rondaView.setBackground(new Color(251,176,92));
        
        container.add(rondaView);

        Map<Integer, CamelStack> camellos = game.getCamels();

        for (CamelStack stack: camellos.values()) {
            for (Camel camel: stack) {
                CirculosView camello = new CirculosView(camel.color, !camel.hasMoved, 75);
                game.subscribe(camello); // para quitar color al moverlos o colorear al acabar ronda
                //camello.setBackground(new Color(250, 235, 190));
                //camello.setBounds(50 + i * 75,300,75,75);
                camello.setPreferredSize(new Dimension(75, 75));
                container.add(camello);
            }
        }
        container.setBackground(new Color(251,176,92));
        bottomBar.add(container, BorderLayout.WEST);
    }

    /**
     * Dibuja los camellos sobre el tablero,
     * teniendo en cuenta el efecto de apilar
     */
    private void addCamels() {
        Map<Integer, CamelStack> camellos = game.getCamels();

        for (Map.Entry<Integer, CamelStack> entry : camellos.entrySet()) {
            if (entry.getKey() < NUM_CELLS) {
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
            JLayeredPane container = cells.get(c.getPosition());
            camelView.resizeCell(container.getWidth(), container.getHeight());

            container.add(camelView);
            container.setLayer(camelView, height + 1);
            // Para redimnesionar al reducir/ampliar la ventana
            container.addComponentListener(new ComponentAdapter() {
                @Override
                public void componentResized(ComponentEvent e) {
                    camelView.resizeCell(e.getComponent().getWidth(), e.getComponent().getHeight());
                }
                @Override
                public void componentMoved(ComponentEvent e) {
                    camelView.resizeCell(e.getComponent().getWidth(), e.getComponent().getHeight());
                }
                @Override
                public void componentShown(ComponentEvent e) {
                    camelView.resizeCell(e.getComponent().getWidth(), e.getComponent().getHeight());
                }
            });
            height++;
        }
    }
}
