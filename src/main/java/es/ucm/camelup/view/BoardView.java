package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.Tile;
import es.ucm.camelup.logic.gameObjects.structures.CamelStack;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static es.ucm.camelup.properties.GameProperties.*;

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
        addRoundCounter();
        addMoveBtns();
    }

    private void initBottomBar() {
        this.bottomBar = new JPanel(new BorderLayout());
        this.add(bottomBar, BorderLayout.SOUTH);
    }

    private void initBoard() {
        this.currentPage = 0;
        this.board = new JPanel(new GridLayout(1, NUM_CELLS_PAGE));
        this.add(board, BorderLayout.CENTER);
        addLayeredCells();
    }

    public void repaintView() {
        // Repinta el tablero actualizado según su estado
        displayCells();
        validateButtons();
    }

    private void addLayeredCells() {
        // No se eliminarán del tablero, cada uno se encargará de borrar su contenido
        for (int i = 0; i < NUM_CELLS_PAGE; i++) {
            JLayeredPane container = new JLayeredPane();
            cells.add(container);
        }
    }
    private void displayCells() {
        // Dibuja el tablero

        //Espacio que queda
        //int adicional = GameProperties.dim.width - (GameProperties.CELL_SIZE * NUM_CELLS_PAGE);
        //Hueco entre celdas
        //int hueco = (adicional / 7) - 1;
        for (int i = 0; i < NUM_CELLS_PAGE; i++) {
            JLayeredPane container = cells.get(i);
            // al hace removeall la anchura y altura se borran, las guardamos
            int prevWidth = container.getWidth();
            int prevHeight = container.getHeight();
            // borramos la casilla y los camellos
            container.removeAll();

            Tile tile = game.tileInPosition((currentPage * NUM_CELLS_PAGE) + i);
            CellView cell = new CellView(tile, (currentPage * NUM_CELLS_PAGE) + (i + 1));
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

            board.add(container);
        }
        //Pintar los camellos
        this.addCamels();
        // Volvemos a pintar el tablero
        board.revalidate();
        board.repaint();
    }
    
    private void addRoundCounter() {
        RondaView rondaView = new RondaView(game.getCurrentStage());
        game.subscribe(rondaView);
        this.add(rondaView,BorderLayout.NORTH);
    }
    
    private void addCamelsRemainingToMove() {
        JPanel container = new JPanel(new FlowLayout(FlowLayout.LEFT));
        Map<Integer, CamelStack> camellos = game.getCamels();

        for (CamelStack stack: camellos.values()) {
            for (Camel camel: stack) {
                CirculosView camello = new CirculosView(camel.color, !camel.hasMoved, 75);
                game.subscribe(camello); // para quitar color al moverlos o colorear al acabar ronda
                camello.setBackground(new Color(250, 235, 190));
                //camello.setBounds(50 + i * 75,300,75,75);
                camello.setPreferredSize(new Dimension(75, 75));
                container.add(camello);
            }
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
            JLayeredPane container = cells.get(c.getPosition() % NUM_CELLS_PAGE);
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

    private boolean isInCurrentPage(int position) {
        return (position / NUM_CELLS_PAGE) == currentPage;
    }

}
