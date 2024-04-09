
package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.Tile;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PutTileView extends JDialog{
	
	JPanel TileView;
    private Tile tile;    

	public PutTileView(Player player){
		init();
        this.setSize(new Dimension(500, 350));
        this.setLocationRelativeTo(null);
        String title = "Colocar loseta";
        if (player.placedTile()) {
            title = "Mover loseta";
        }
        this.setTitle(title);
	}
    public Tile showView() {
        this.tile = new Tile();
        setModal(true);
        setVisible(true);

        return tile;
    }
	
    private void init() {
    	//JLayeredPane container = new JLayeredPane();
    	JPanel losetas = new JPanel(new GridLayout(4, 4));
    	losetas.setPreferredSize(new Dimension(100, 200));
    	losetas.setBackground(new Color(251,176,92));
    	
    	this.getContentPane().setBackground(new Color(251,176,92));
    	
        for (Integer img_casilla = 1; img_casilla < 17; img_casilla++) { //Creamos una matriz con las idstintas losetas que se pueden selecionar
        	
        	ImageIcon imageIcon = new ImageIcon("./imagenes/imagenes_casillas/casilla" + Integer.toString(img_casilla) + ".gif");
        
            JLabel label = new JLabel(imageIcon);
            
            label.setName(Integer.toString(img_casilla));
            label.setPreferredSize(new Dimension(50, 50));
            
            label.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent me) {
                	//showConfirmation(label);
                	showDirectionSelection(label);
                  }
                });
            losetas.add(label);
        }
        
        //Creamos el titulo
        JLabel title = new JLabel("SELECCIONE LA CASILLA");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        
        //Anadimos las casillas a la ventanas
        //container.add(title, BorderLayout.NORTH, JLayeredPane.DEFAULT_LAYER);
        //container.add(losetas, BorderLayout.CENTER, JLayeredPane.DEFAULT_LAYER);
        this.add(title, BorderLayout.NORTH, JLayeredPane.DEFAULT_LAYER);
        this.add(losetas, BorderLayout.CENTER, JLayeredPane.DEFAULT_LAYER);
        //this.add(container, BorderLayout.NORTH);
    }
    private void showDirectionSelection(JLabel pressed) {
        this.tile.position = Integer.parseInt(pressed.getName()) - 1; // la posición seleccionada

        JPanel tilePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        tilePanel.setBackground(new Color(251,176,92));
        tilePanel.add(pressed);

        JButton backward = new JButton("<-"); // hacia atras
        backward.setToolTipText("Retrocede");
        
        JButton forward = new JButton("->"); // hacia delante
        forward.setToolTipText("Avanza");
        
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
        JPanel container = new JPanel(new BorderLayout());
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.add(backward);
        btnPanel.add(forward);
        
        btnPanel.setBackground(new Color(251,176,92));
        
        container.add(tilePanel, BorderLayout.NORTH);
        container.add(btnPanel, BorderLayout.CENTER);
        
        this.setContentPane(container);
        this.repaint();
        this.revalidate();
    }
    
    /*private void showConfirmation(JLabel pressed) {
        JPanel confirmationPanel = new JPanel();

        JLabel confirmationMsg = new JLabel("Seguro que quiere seleccionar la casilla " + pressed.getName() + "?");
        confirmationMsg.setHorizontalAlignment(SwingConstants.CENTER);

        //Creamos los botones para que el usuario pueda confirmar si ha seleccionado la casilla orrecta
        JButton confirm = new JButton("SI");
        JButton nConfirm = new JButton("NO");

        confirm.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	showDirectionSelection(pressed);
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
        btnPanel.setBackground(new Color(251,176,92));
        btnPanel.add(confirm);
        btnPanel.add(nConfirm);
 
        confirmationPanel.add(btnPanel, BorderLayout.CENTER);
        confirmationPanel.setBackground(new Color(251,176,92));

        this.add(confirmationPanel, BorderLayout.CENTER);

        //Para que se se observen los cambios en tiempo real
        this.revalidate();
        this.repaint();
    }*/
}
