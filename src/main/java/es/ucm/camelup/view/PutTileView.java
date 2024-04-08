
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
    	JPanel losetas = new JPanel(new GridLayout(4, 4));
    	losetas.setPreferredSize(new Dimension(100, 200));
    	losetas.setBackground(new Color(251,176,92));
        for (Integer img_casilla = 1; img_casilla < 17; img_casilla++) { //Creamos una matriz con las idstintas losetas que se pueden selecionar
        	/*
        	ImageIcon imageIcon = new ImageIcon("./imagenes/imagenes_casillas/casilla" + Integer.toString(img_casilla) + ".png");
            Image image = imageIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            ImageIcon scaledImageIcon = new ImageIcon(image);
            JLabel label = new JLabel(scaledImageIcon);
            */
            JLabel label = new JLabel(img_casilla.toString(), SwingConstants.CENTER);
            label.setPreferredSize(new Dimension(50, 50));
            label.setBorder(BorderFactory.createLineBorder(Color.black));
            label.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent me) {
                    showDirectionSelection(label);
                  }
                });
            losetas.add(label);
        }
        
        //Creamos el titulo
        JLabel title = new JLabel("SELECCIONE LA CASILLA");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        
        //Anadimos el titulo y las casillas a la ventana
        this.add(title, BorderLayout.NORTH);
        this.add(losetas, BorderLayout.NORTH);
        
    }
    private void showDirectionSelection(JLabel pressed) {
        this.tile.position = Integer.parseInt(pressed.getText()) - 1; // la posición seleccionada

        JPanel tilePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        tilePanel.add(pressed);

        JButton backward = new JButton("<-"); // hacia atras
        JButton forward = new JButton("->"); // hacia delante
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

        container.add(tilePanel, BorderLayout.NORTH);
        container.add(btnPanel, BorderLayout.CENTER);
        this.setContentPane(container);
        this.repaint();
        this.revalidate();
    }
}
