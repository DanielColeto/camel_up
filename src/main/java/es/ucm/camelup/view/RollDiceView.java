package es.ucm.camelup.view;

import static es.ucm.camelup.properties.GameProperties.DEFAULT_CAMELS;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import es.ucm.camelup.logic.Game;
import utils.Pair;

import java.util.Random;
import java.util.HashMap;


public class RollDiceView extends JDialog{

	private JLayeredPane rollDiceView; 
	private Game game;
	private double temporizador = 2;

	public RollDiceView(Game game){
		this.game = game;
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
                ImageIcon imageIconColor = new ImageIcon("./imagenes/auxiliares/colores/interrogante/" + colores.get(randomNumberColor) + "Interrogante.png");
                ImageIcon imageIconDado = new ImageIcon("./imagenes/auxiliares/dados/" +  String.valueOf(randomNumberDado) + ".png");

                labelColor.setIcon(imageIconColor);
                labelDado.setIcon(imageIconDado);
                
                if (temporizador == 0) {
                	temporizadorIcono.stop();
                	//Mostramos los resultados de tirar el dado
                	ImageIcon imageIconColorFinal = new ImageIcon("./imagenes/auxiliares/colores/noInterrogante/" + res.t.toLowerCase() + ".png");
                    ImageIcon imageIconDadoFinal = new ImageIcon("./imagenes/auxiliares/dados/" +   String.valueOf(res.u) + ".png");

                	labelColor.setIcon(imageIconColorFinal);
                	labelDado.setIcon(imageIconDadoFinal);
                   
                }
                
            }
        });
        temporizadorIcono.setRepeats(true);
        temporizadorIcono.start();
    
        final Timer temporizadorCuentaAtras = new Timer(1000, null);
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
    	
    	okBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	setVisible(false);
            	dispose();
            }
        });
    	
    	okBtn.setBounds(200, 260, 70, 35);
        rollDiceView.add(okBtn, JLayeredPane.DEFAULT_LAYER);
        
        this.add(rollDiceView);
        this.repaint();
        this.revalidate();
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
    
}