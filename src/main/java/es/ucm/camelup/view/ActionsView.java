package es.ucm.camelup.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.net.URI;

public class ActionsView extends JPanel {
    /**
     * Representa la vista encargada de mostrar las acciones
     */

    public ActionsView() {
    	super(new BorderLayout());
    	this.
        init();
    }
    private void init() {
        this.setPreferredSize(new Dimension(500, 350));
        this.setBorder(BorderFactory.createLineBorder(Color.black));
        this.setBackground(new Color(250,235,190));
        crearTirarDadoBtn();
        crearApostarRondaBtn();
        crearApostarPartidaBtn();
        
    }
    
    public void crearTirarDadoBtn() {
    	Icon icono = new ImageIcon("./imagenes/iconos/dado.png");
    	JButton tirarDadoBtn = new JButton("Tirar dado",icono);
    	
    	tirarDadoBtn.setHorizontalTextPosition(JLabel.LEFT);
    	tirarDadoBtn.setVerticalTextPosition(JLabel.CENTER);
    	tirarDadoBtn.setLocation(550, 380);
    	
    	quitarFondoBtn(tirarDadoBtn);
    	
    	tirarDadoBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               
            }
        });
        this.add(tirarDadoBtn);
    }
    public void crearApostarRondaBtn() {
    	JButton apostarRondaBtn = new JButton("Apostar por ronda");
    	apostarRondaBtn.setHorizontalTextPosition(JLabel.CENTER);
    	apostarRondaBtn.setVerticalTextPosition(JLabel.CENTER);
    	
    	quitarFondoBtn(apostarRondaBtn);
    	
        this.add(apostarRondaBtn);
    }
    public void crearApostarPartidaBtn() {
    	JButton apostarPartida = new JButton("Tirar dado");
    	apostarPartida.setHorizontalTextPosition(JLabel.CENTER);
    	apostarPartida.setVerticalTextPosition(JLabel.CENTER);
    	
    	quitarFondoBtn(apostarPartida);
    	
        this.add(apostarPartida);
    }
    
    private void quitarFondoBtn(JButton btn) {
    	btn.setBorderPainted(false); 
    	btn.setContentAreaFilled(false); 
    	btn.setFocusPainted(false); 
    	btn.setOpaque(false);
    }
}
