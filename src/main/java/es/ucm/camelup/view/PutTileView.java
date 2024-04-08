
package es.ucm.camelup.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PutTileView extends JDialog{
	
	JPanel TileView;
	
	PutTileView(){
		init();
        this.setSize(new Dimension(500, 350));
        this.setLocationRelativeTo(null);
        this.setTitle("Seleccionar Casilla");
        setModal(true);
        setVisible(true);
	}
	
    private void init() {
    	JPanel losetas = new JPanel(new GridLayout(4, 4));
    	losetas.setPreferredSize(new Dimension(100, 200));
    	losetas.setBackground(new Color(251,176,92));
        for (int img_casilla = 1; img_casilla < 17; img_casilla++) { //Creamos una matriz con las idstintas losetas que se pueden selecionar
        	ImageIcon imageIcon = new ImageIcon("./imagenes/imagenes_casillas/casilla" + Integer.toString(img_casilla) + ".png"); 
            Image image = imageIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            ImageIcon scaledImageIcon = new ImageIcon(image);
            JLabel label = new JLabel(scaledImageIcon);
            label.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent me) {
                	showConfirmation();
                  }
                });;
            losetas.add(label);
        }
        
        //Creamos el titulo
        JLabel title = new JLabel("SELECCIONE LA CASILLA");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        
        //Anadimos el titulo y las casillas a la ventana
        this.add(title, BorderLayout.NORTH);
        this.add(losetas, BorderLayout.NORTH);
        
    }
    private void showConfirmation() {
        JPanel confirmationPanel = new JPanel();
        
        JLabel confirmationMsg = new JLabel("Seguro que quiere seleccionar esta casilla?");
        confirmationMsg.setHorizontalAlignment(SwingConstants.CENTER);
        
        //Creamos los botones para que el usuario pueda confirmar si ha seleccionado la casilla orrecta
        JButton confirm = new JButton("SI");
        JButton nConfirm = new JButton("NO");

        confirm.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false); //Si el usuario confirma, cerramos la ventana
                dispose();
            }
        });

        nConfirm.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                confirmationPanel.setVisible(false); // Si el usuario se ha equivocado de casilla, dejamos que vuelva a seleccionar
            }
        });

        confirmationPanel.setLayout(new BorderLayout());
        confirmationPanel.add(confirmationMsg, BorderLayout.NORTH);
        
        //Creamos un panel para los botones
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.add(confirm);
        btnPanel.add(nConfirm);
        confirmationPanel.add(btnPanel, BorderLayout.CENTER);
        
        this.add(confirmationPanel, BorderLayout.SOUTH);
        
        //Para que se se observen los cambios en tiempo real
        this.revalidate();
        this.repaint();
    }
}
