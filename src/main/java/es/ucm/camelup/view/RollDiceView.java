package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import utils.Pair;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.List;


public class RollDiceView extends JDialog{

	private JLayeredPane rollDiceView; 
	private Game game;
	private double temporizador = 2;
	boolean esBot;
	private List<JButton> listaBotones = new ArrayList<>();
	
	public RollDiceView(Game game, boolean esBot){
		this.game = game;
		this.esBot = esBot;
		init();
        this.setSize(new Dimension(500, 350));
        this.setLocationRelativeTo(null);
        String title = "Tirar dado";
        this.setTitle(title);
        setModal(true);
        setVisible(true);
	}
  
	private void init() {
		rollDiceView = new JLayeredPane();
    	this.getContentPane().setBackground(new Color(251,176,92));
    	
    	JButton TirarBtn = new JButton("Tirar");
    	TirarBtn.setBackground(new Color(252, 197, 26));
    	
    	listaBotones.add(TirarBtn);
    	TirarBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	TirarBtn.setVisible(false);
            	mostrarResultado();
            }
        });
    	
    	TirarBtn.setBounds(200, 10, 70, 35);
        rollDiceView.add(TirarBtn, JLayeredPane.DEFAULT_LAYER);
        
        this.add(rollDiceView);
        this.repaint();
        this.revalidate();
        
        //Por si es bot
        Timer swingTimer = new Timer(2000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                
            	pulsarTirar();
                // Detén el temporizador si no necesitas más ejecuciones repetidas
                ((Timer) e.getSource()).stop();
            }
        });

        if(this.esBot) {
        	swingTimer.start();
        }
	}
    private void mostrarResultado() {
    	
    	HashMap<Integer, String> colores = crearDiccionarioColores(); //Diccionario que asocia un número a un color
    	
    	Random random = new Random();
    	
    	//Creamos el temporizador
    	JLabel tmp = new JLabel(String.valueOf(temporizador));
    	tmp.setBounds(220, -50, 400, 400);
    	Font labelFont = tmp.getFont();
    	tmp.setFont(new Font(labelFont.getName(), Font.ITALIC, 24)); //Cambiamos la fuente y tamaño del temporizador
    	tmp.setVisible(true);
    	
    	//Creamos el label para que muestre los colores
    	JLabel labelColor = new JLabel();
    	labelColor.setBounds(-85, -50, 400, 400);
        
    	//Creamos el label para que muestre el dado
    	JLabel labelDado = new JLabel();
    	labelDado.setBounds(165, -50, 400, 400);
    	
    	//Añadimos todo al panel
        rollDiceView.add(labelColor, JLayeredPane.PALETTE_LAYER);
        rollDiceView.add(labelDado, JLayeredPane.PALETTE_LAYER);
        rollDiceView.add(tmp, JLayeredPane.PALETTE_LAYER);
        
        //Tiramos el dado (lógica)
        Pair<String, Integer> res = game.rollDice();
        
        //Creamos temporizadores para que vayan cambiando los posibles colores (tienen interrogante)
        final Timer temporizadorIcono = new Timer(200, null);
        temporizadorIcono.addActionListener(new ActionListener() {
        	@Override
        	public void actionPerformed(ActionEvent ae) {
                //Cada 200 ms se cambia el color
        		int randomNumberColor = random.nextInt(6-1) + 1;
                int randomNumberDado = random.nextInt(4-1) + 1;
                ImageIcon imageIconColor = new ImageIcon(getClass().getResource("/imagenes/auxiliares/colores/interrogante/" + colores.get(randomNumberColor) + "Interrogante.png"));
                ImageIcon imageIconDado = new ImageIcon(getClass().getResource("/imagenes/auxiliares/dados/" +  String.valueOf(randomNumberDado) + ".png"));

                labelColor.setIcon(imageIconColor);
                labelDado.setIcon(imageIconDado);
                
                if (temporizador == 0) {
                	temporizadorIcono.stop();
                	//Mostramos los resultados de tirar el dado
                	ImageIcon imageIconColorFinal = new ImageIcon(getClass().getResource("/imagenes/auxiliares/colores/noInterrogante/" + res.t.toLowerCase() + ".png"));
                    ImageIcon imageIconDadoFinal = new ImageIcon(getClass().getResource("/imagenes/auxiliares/dados/" +   String.valueOf(res.u) + ".png"));

                	labelColor.setIcon(imageIconColorFinal);
                	labelDado.setIcon(imageIconDadoFinal);
                   
                }
                
            }
        });
        temporizadorIcono.setRepeats(true);
        temporizadorIcono.start();
    
        final Timer temporizadorCuentaAtras = new Timer(500, null);
        temporizadorCuentaAtras.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
 
            	temporizador -= 1;
                tmp.setText(String.valueOf(temporizador)); 
                if (temporizador == 0) {
                	temporizadorCuentaAtras.stop();
                	//Cuando se llega a 0 se le muestra al usuario un botón para que se cierre la ventana
                    confirmResult();  	 
                }
            }
        });
        temporizadorCuentaAtras.setRepeats(true);
        temporizadorCuentaAtras.start(); 
    }
    
    private void confirmResult() {
    	JButton okBtn = new JButton("OK");
    	okBtn.setBackground(new Color(252, 197, 26));
    	
    	listaBotones.add(okBtn);
    	
    	okBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	setVisible(false);
            	dispose();
            }
        });
    	
    	okBtn.setBounds(200, 260, 70, 35);
        rollDiceView.add(okBtn, JLayeredPane.DEFAULT_LAYER);
        
        //this.add(rollDiceView);
        this.repaint();
        this.revalidate();
        
        
        
        
        Timer swingTimer = new Timer(2000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                
            	pulsarOk();
                // Detén el temporizador si no necesitas más ejecuciones repetidas
                ((Timer) e.getSource()).stop();
            }
        });

        if(this.esBot) {
        	swingTimer.start();
        }
        
       
        
    }
    
    private HashMap<Integer, String> crearDiccionarioColores() {
    	HashMap<Integer, String> colores = new HashMap<Integer, String>();
    	
    	colores.put(1, "white");
    	colores.put(2, "green");
    	colores.put(3, "purple");
    	colores.put(4, "red");
    	colores.put(5, "blue");
    	
    	return colores;
    }
    /*
    public List<JButton> botonesVista() {
    	if(this.listaBotones != null) {
    		return this.listaBotones;
    	}
    	else {
    		return null;
    	}
    }
    */
    private void pulsarOk() {
    	if(esBot) {
    		
    		try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
    		
    		this.listaBotones.get(1).doClick();
    	}
    }
    
    private void pulsarTirar() {
    	if(esBot) {
    		/*
    		try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			*/
    		this.listaBotones.get(0).doClick();
    	}
    }
    
}