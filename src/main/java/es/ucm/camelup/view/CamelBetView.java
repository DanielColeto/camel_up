package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.Bet;
import es.ucm.camelup.logic.gameObjects.Bot;
import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import utils.Pair;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.util.List;
import java.util.Random;

import static es.ucm.camelup.properties.GameProperties.DEFAULT_CAMELS;

public class CamelBetView extends JDialog implements MouseListener {

    private Bet bet;
    private boolean isGameBet; // si la apuesta es por partida
    private Game game;
    private Player player;
    private List<JPanel> listaPanelesCamellos = new ArrayList<>();
    private boolean gameBetDirection;
    
    public CamelBetView(Game game, Player player) {
    	this.game = game;
    	this.player = player;
    }

    public Bet showView(String title, boolean isGameBet) {
        this.bet = new Bet();
        this.isGameBet = isGameBet;
        init();
        this.setSize(new Dimension(500, 350));
        this.setLocationRelativeTo(null);
        this.setTitle(title);
        setModal(true);
        
        //Establecer un borde general para la ventana para evitar que los componentes toquen los bordes de la ventana
        ((JPanel)this.getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));

        // Cambiar el fondo de la ventana a un color arena claro
        this.getContentPane().setBackground(new Color(233, 221, 198)); // Un beige claro similar a la arena

        // Cambiar el estilo del título
        JLabel titleLabel = (JLabel)this.getContentPane().getComponent(0); // Asumiendo que el título es el primer componente
        titleLabel.setFont(new Font("Serif", Font.BOLD, 18));
        titleLabel.setForeground(new Color(153, 117, 77)); // Un marrón suave
        
        //Si es turno de bot
        Timer swingTimer = new Timer(2000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	
            	JPanel panelCamello = null;
            	Bot jugador = (Bot) player;
            	
            	if(isGameBet) {
            		Pair<Integer, Boolean> seleccion = jugador.seleccionarGameBet(game);
            		
            		//eleccion = jugador.seleccionarGameBet(game);
            		gameBetDirection = seleccion.u;
            		panelCamello = listaPanelesCamellos.get(seleccion.t);
            	}
            	else {
            		Integer seleccion = jugador.seleccionarRoundBet(game);
            		panelCamello = listaPanelesCamellos.get(seleccion);
            	}
            	 
            	
            	MouseEvent simulatedEvent = new MouseEvent(
            			panelCamello,
                        MouseEvent.MOUSE_CLICKED,
                        System.currentTimeMillis(),
                        0,
                        panelCamello.getWidth() / 2,
                        panelCamello.getHeight() / 2,
                        1, // Número de clics
                        false // Si se presionó o no un modificador (por ejemplo, Shift o Ctrl)
                    );
            	
            	for (MouseListener listener : panelCamello.getMouseListeners()) {
                    listener.mouseClicked(simulatedEvent);
                }
                
                // Detén el temporizador si no necesitas más ejecuciones repetidas
                ((Timer) e.getSource()).stop();
            }
        });
        
        if(this.player.isBot()) {
        	swingTimer.start();
        }
        
        
        setVisible(true);
        
        
        return bet;
    }

    private void init() {
        JPanel camelList = new JPanel(new FlowLayout(FlowLayout.CENTER));
        camelList.setBackground(new Color(233, 221, 198)); // Estilo arena.
        camelList.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (CamelColor color : DEFAULT_CAMELS) {
            JPanel cam = new CamelView(new Camel(color));
            cam.addMouseListener(this);
            listaPanelesCamellos.add(cam);
            cam.setPreferredSize(new Dimension(70, 70));
            cam.setBackground(new Color(198, 164, 126)); //Un color más oscuro para un mayor contraste.
            cam.setBorder(new LineBorder(new Color(139, 69, 19), 2, true)); // Bordes redondeados con esquinas suavizadas.
            camelList.add(cam);
        }

        JLabel title = new JLabel("SELECCIONE CAMELLO A APOSTAR");
        title.setFont(new Font("Serif", Font.BOLD, 18));
        title.setForeground(new Color(129, 109, 92));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        this.add(title, BorderLayout.NORTH);
        this.add(camelList, BorderLayout.CENTER);
    }
    
    private void showWinLoseSelection(CamelView selectedCamel) {
    	JPanel camelPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        camelPanel.add(selectedCamel);
        camelPanel.setBackground(new Color(238, 232, 213));
        camelPanel.setBorder(BorderFactory.createLineBorder(new Color(153, 153, 153), 2));

        JButton win = new JButton("GANARÁ");
        win.setBackground(new Color(244, 164, 96));
        win.setForeground(Color.WHITE);
        win.setFont(new Font("Helvetica", Font.BOLD, 16));
        win.setBorder(BorderFactory.createRaisedBevelBorder());
        
        JButton lose = new JButton("PERDERÁ");
        lose.setBackground(new Color(139, 69, 19));
        lose.setForeground(Color.WHITE);
        lose.setFont(new Font("Helvetica", Font.BOLD, 16));
        lose.setBorder(BorderFactory.createRaisedBevelBorder());
        
        
        win.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                bet.forWin = true;
                setVisible(false);
                dispose();
            }
        });

        lose.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                bet.forWin = false;
                setVisible(false);
                dispose();
            }
        });
        JPanel container = new JPanel(new BorderLayout());
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.add(win);
        btnPanel.add(lose);
        btnPanel.setBackground(new Color(233, 221, 198));
    
        
        container.add(camelPanel, BorderLayout.NORTH);
        container.add(btnPanel, BorderLayout.CENTER);
        container.setBackground(new Color(233, 221, 198));
        
        this.setContentPane(container);
        
        
        
        //Por si es bot
        Timer swingTimer = new Timer(3000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                
                if(gameBetDirection) {
                	win.doClick();
                }
                else {
                	lose.doClick();
                }
            	
                // Detén el temporizador si no necesitas más ejecuciones repetidas
                ((Timer) e.getSource()).stop();
            }
        });

        if(this.player.isBot()) {
        	swingTimer.start();
        }
        
    }

    private void selectCamel(MouseEvent e) {
        CamelView cView = ((CamelView) e.getSource());
        bet.camelColor = cView.camello.color;
        if (isGameBet) {
            // Si es apuesta por partida
            showWinLoseSelection(cView);
        } else {
            dispose();
        }
        this.repaint();
        this.revalidate();
    }
    @Override
    public void mouseClicked(MouseEvent e) {
        selectCamel(e);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        selectCamel(e);
    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}