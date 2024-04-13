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
	private double temporizador = 3;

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
    	
    	TirarBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	mostrarResultado();
            }
        });
    	
    	TirarBtn.setBounds(237, 0, 90, 50);
        rollDiceView.add(TirarBtn, JLayeredPane.DEFAULT_LAYER);
        
        this.add(rollDiceView);
        this.repaint();
        this.revalidate();
	}
    private void mostrarResultado() {
    	
    	HashMap<Integer, String> colores = crearDiccionarioColores();
    	
    	Random random = new Random();
    	
    	int randomNumber;
    	
    	JLabel tmp = new JLabel(String.valueOf(temporizador));
    	tmp.setBounds(237, -50, 400, 400);
    	Font labelFont = tmp.getFont();
    	tmp.setFont(new Font(labelFont.getName(), Font.ITALIC, 24));
    	
    	tmp.setVisible(true);
    	
    	JLabel labelColor = new JLabel();
    	labelColor.setBounds(-70, -50, 400, 400);
        
        rollDiceView.add(labelColor, JLayeredPane.PALETTE_LAYER);
        rollDiceView.add(tmp, JLayeredPane.PALETTE_LAYER);
        
        final Timer temporizadorIcono = new Timer(200, null);
        temporizadorIcono.addActionListener(new ActionListener() {
        	@Override
        	public void actionPerformed(ActionEvent ae) {
                int randomNumber = random.nextInt(6-1) + 1;
                ImageIcon imageIcon = new ImageIcon("./imagenes/auxiliares/colores/interrogante/" + colores.get(randomNumber) + "Interrogante.png");
                labelColor.setIcon(imageIcon);
                
                if (temporizador == 0) {
                	temporizadorIcono.stop();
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
                }
            }
        });
        temporizadorCuentaAtras.setRepeats(true);
        temporizadorCuentaAtras.start();
        
        Pair<String, Integer> res = game.rollDice();
        
        JLabel colorRes = new JLabel("Color: " + res.t);
        JLabel numeroRes = new JLabel("Numero: " + String.valueOf(res.u));
        
        colorRes.setBounds(300, 0, 100, 50);
        numeroRes.setBounds(300, 50, 100, 50);
        
        rollDiceView.add(colorRes, JLayeredPane.MODAL_LAYER);
        rollDiceView.add(numeroRes, JLayeredPane.MODAL_LAYER);
        
        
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