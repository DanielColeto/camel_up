
package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.Bot;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.Tile;
import utils.Pair;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static es.ucm.camelup.properties.GameProperties.DARK_ORANGE;

public class PutTileView extends JDialog{
	
	private JLayeredPane TileView;
	private JPanel btnPanel;
    private Tile tile;  
    private Game game;
    private Player player;
    private List<JLabel> listaLosetas = new ArrayList<>();
    private boolean direccionLosetaBot;

	public PutTileView(Game game, Player player){
		this.game = game;
    	this.player = player;
        this.setSize(new Dimension(500, 350));
        this.setLocationRelativeTo(null);
        String title = "Colocar loseta";
        if (player.placedTile()) {
            title = "Mover loseta";
        }
        this.setTitle(title);
        init();
        
        
	}
    public Tile showView() {
        this.tile = new Tile();
        setModal(true);
        setVisible(true);

        return tile;
    }
	
    private void init() {
    	TileView = new JLayeredPane();
    	
    	JPanel losetas = new JPanel(new GridLayout(4, 4));
    	losetas.setPreferredSize(new Dimension(100, 200));
    	losetas.setOpaque(false);
    	
    	this.getContentPane().setBackground(DARK_ORANGE);
    	
        for (Integer img_casilla = 1; img_casilla < 17; img_casilla++) { //Creamos una matriz con las distintas losetas que se pueden selecionar
        	
        	ImageIcon imageIcon = new ImageIcon(getClass().getResource("/imagenes/imagenes_casillas/casilla" + Integer.toString(img_casilla) + ".gif"));
        
            JLabel label = new JLabel(imageIcon);
            
            label.setName(Integer.toString(img_casilla));
            label.setPreferredSize(new Dimension(50, 50));
            
            label.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent me) {
                	showDirectionSelection(label);
                  }
                });
            losetas.add(label);
            
            listaLosetas.add(label);
        }
        
        //Creamos el titulo
        JLabel title = new JLabel("SELECCIONE LA CASILLA");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        
        //Anadimos las casillas a la ventanas
        title.setBounds(0, 0, 500, 50); 
        losetas.setBounds(0, 50, 500, 200);
        TileView.add(title, JLayeredPane.DEFAULT_LAYER);
        TileView.add(losetas, JLayeredPane.DEFAULT_LAYER);
        
        this.add(TileView);
        
        
        checkBots();
        
        
    }
    private void showDirectionSelection(JLabel pressed) {
        this.tile.position = Integer.parseInt(pressed.getName()) - 1; //la posicion seleccionada

        //Creamos el bot�n hacia atr�s
    	ImageIcon imageRetrocede = new ImageIcon(getClass().getResource("/imagenes/auxiliares/flechas/flecha_izquierda.png"));
        JButton backward = new JButton(imageRetrocede); 
        backward.setBackground(new Color(252, 197, 26));
        backward.setToolTipText("Retrocede");
        
        //Creamos el bot�n hacia delante
    	ImageIcon imageAvanza = new ImageIcon(getClass().getResource("/imagenes/auxiliares/flechas/flecha_derecha.png"));
        JButton forward = new JButton(imageAvanza); 
        forward.setBackground(new Color(252, 197, 26));
        forward.setToolTipText("Avanza");
        
        //A�adimos las acciones que hace cada bot�n
        forward.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                tile.ahead = true;
                setVisible(false);
                dispose();
            }
        });

        backward.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                tile.ahead = false;
                setVisible(false);
                dispose();
            }
        });

        //Creamos el JPanel con los botones de avanzar y retroceder
        JPanel newButtonPanel = new JPanel(new GridLayout(2,1));
        newButtonPanel.add(backward);
        newButtonPanel.add(forward);
        newButtonPanel.setOpaque(false);
        
        //Colocamos los botones a la derecha de la casilla seleccionada
        int label_posX = pressed.getBounds().x;
        int label_posY = pressed.getBounds().y;
        newButtonPanel.setBounds(label_posX + 80, label_posY + 60, 25, 30);
        
        
        //Si el jugador ya habia presionado otra casilla, quitamos los botones de avanzar y retroceder de la anterior casilla
        if (btnPanel != null) {
        	TileView.remove(btnPanel);
        }

        btnPanel = newButtonPanel;
        
        TileView.add(btnPanel, JLayeredPane.PALETTE_LAYER);
        
        this.repaint();
        this.revalidate();
        
        
        Timer swingTimer = new Timer(2000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                if(direccionLosetaBot) {
                	forward.doClick();
                }
                else {
                	backward.doClick();
                }
                // Detén el temporizador si no necesitas más ejecuciones repetidas
                ((Timer) e.getSource()).stop();
            }
        });

        if(this.player.isBot()) {
        	swingTimer.start();
        }
        
        
    }
    
    private void checkBots() {
    	if(this.player.isBot()) {
    		Timer swingTimer = new Timer(2000, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                	
                	JLabel label = null;
                	Bot jugador = (Bot) player;
                	
                	Pair<Integer, Boolean> seleccion = jugador.seleccionarLoseta(game);
                	direccionLosetaBot = seleccion.u;
                	label = listaLosetas.get(seleccion.t);
                	
                	MouseEvent simulatedEvent = new MouseEvent(
                			label,
                            MouseEvent.MOUSE_CLICKED,
                            System.currentTimeMillis(),
                            0,
                            label.getWidth() / 2,
                            label.getHeight() / 2,
                            1, // Número de clics
                            false // Si se presionó o no un modificador (por ejemplo, Shift o Ctrl)
                        );
                	
                	for (MouseListener listener : label.getMouseListeners()) {
                        listener.mouseClicked(simulatedEvent);
                    }
                    
                    // Detén el temporizador si no necesitas más ejecuciones repetidas
                    ((Timer) e.getSource()).stop();
                }
            });
            
            	swingTimer.start();
            
    	}
    }
    
}