package es.ucm.camelup.view;

import es.ucm.camelup.logic.Game;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;
import utils.Pair;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static es.ucm.camelup.properties.GameProperties.DARK_ORANGE;
import static es.ucm.camelup.properties.GameProperties.DEFAULT_CAMELS;


public class RollDiceView extends JPanel{

	private Game game;
	private ActionsView actionsView;
	private double temporizador = 1000; // 1 segundo
    private int currColor;
    private int currNumber;
	//private Player player;;
	//private List<JButton> listaBotones = new ArrayList<>();

	public RollDiceView(Game game, ActionsView actionsView){
		this.game = game;
        this.actionsView = actionsView;
		//this.player = player;
		init();
        this.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        this.setPreferredSize(new Dimension(170, 0));
	}
  
	private void init() {
    	this.setBackground(DARK_ORANGE);
        mostrarResultado();
        this.repaint();
        this.revalidate();
        /*
        //Por si es bot
        Timer swingTimer = new Timer(2000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                
            	pulsarTirar();
                // Detén el temporizador si no necesitas más ejecuciones repetidas
                ((Timer) e.getSource()).stop();
            }
        });

        if(this.player.isBot()) {
        	swingTimer.start();
        }*/
	}

    private Color camelColorToColor(CamelColor camelColor) {
        Color res = null;
        if(camelColor == CamelColor.BLUE){
            res =  new Color(85,201,255);
        }
        else if(camelColor == CamelColor.GREEN) {
            res =  new Color(89, 198, 116);
        }
        else if(camelColor == CamelColor.RED) {
            res =  new Color(255, 74, 51);
        }
        else if(camelColor == CamelColor.PURPLE) {
            res =  new Color(243, 148, 255);
        }
        else if(camelColor == CamelColor.WHITE) {
            res =  new Color(245, 245, 245);
        }
        return res;
    }

    private void mostrarResultado() {
    	/*
    	HashMap<Integer, String> colores = crearDiccionarioColores(); //Diccionario que asocia un número a un color
    	
    	Random random = new Random();
    	
    	//Creamos el temporizador
    	JLabel tmp = new JLabel(String.valueOf(temporizador));
    	tmp.setBounds(220, -50, 400, 400);
    	Font labelFont = tmp.getFont();
    	tmp.setFont(new Font(labelFont.getName(), Font.ITALIC, 24)); //Cambiamos la fuente y tamaño del temporizador
    	tmp.setVisible(true);
    	*/
        currNumber = 1;
        currColor = 0;
    	//Creamos el label para que muestre los colores
    	JLabel labelNumber = new JLabel();
        labelNumber.setFont(new Font(labelNumber.getName(), Font.ITALIC, 64)); //Cambiamos la fuente y tamaño del temporizador
        labelNumber.setHorizontalAlignment(SwingConstants.CENTER);
        labelNumber.setVerticalAlignment(SwingConstants.CENTER);
        this.add(labelNumber);

        int delay = 100; // cada cuanto cambia

        //Creamos temporizadores para que vayan cambiando los posibles colores (tienen interrogante)
        final Timer temporizadorIcono = new Timer(delay, null);
        temporizadorIcono.addActionListener(new ActionListener() {
        	@Override
        	public void actionPerformed(ActionEvent ae) {
                setBackground(camelColorToColor(DEFAULT_CAMELS[currColor]));
                labelNumber.setText(String.valueOf(currNumber));
                temporizador -= delay;
                if (temporizador <= 0) {
                    //Tiramos el dado (lógica)
                    Pair<String, Integer> res = game.rollDice();
                	temporizadorIcono.stop();
                	//Mostramos los resultados de tirar el dado
                    setBackground(camelColorToColor(CamelColor.valueOf(res.t)));
                    labelNumber.setText(String.valueOf(res.u));
                    Timer wait = new Timer(400,new ActionListener() { @Override public void actionPerformed(ActionEvent ae2) {actionsView.devolverBotones();}});
                    wait.setRepeats(false);
                    wait.start();
                }
                currColor = (currColor + 1) % DEFAULT_CAMELS.length;
                currNumber = (currNumber % 3) + 1;
                
            }
        });
        temporizadorIcono.setRepeats(true);
        temporizadorIcono.start();
        /*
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
        temporizadorCuentaAtras.start(); */
    }
    /*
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
        content.add(okBtn, JLayeredPane.DEFAULT_LAYER);
        
        //this.add(content);
        this.repaint();
        this.revalidate();
        
        
        
        
        Timer swingTimer = new Timer(10, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                
            	pulsarOk();
                // Detén el temporizador si no necesitas más ejecuciones repetidas
                ((Timer) e.getSource()).stop();
            }
        });

        if(this.player.isBot()) {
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

    public List<JButton> botonesVista() {
    	if(this.listaBotones != null) {
    		return this.listaBotones;
    	}
    	else {
    		return null;
    	}
    }
    */
    /*
    private void pulsarOk() {
    	if(player.isBot()) {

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
    	if(player.isBot()) {
    		this.listaBotones.get(0).doClick();
    	}
    }*/

}