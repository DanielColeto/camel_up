package es.ucm.camelup.view;

import java.awt.*;
import java.awt.geom.*;

import javax.swing.*;

import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

public class CirculosView extends JPanel {
    private static final Integer ladoCirculo = 50;
	private Color color;
    private boolean relleno;
    private Integer ladoPanel;

    public CirculosView(CamelColor color, boolean relleno, Integer ladoPanel) {
        this.color = camelColorToColor(color);
        this.relleno = relleno; 
        this.ladoPanel = ladoPanel;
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
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g; 
        
        Ellipse2D.Double circle = new Ellipse2D.Double((ladoPanel - ladoCirculo) / 2,(ladoPanel - ladoCirculo) / 2, ladoCirculo, ladoCirculo);

        if (relleno) {
            g2d.setColor(color);
            g2d.fill(circle); 
        }

        g2d.setStroke(new BasicStroke(2)); // Grosor del borde: 2 píxeles

        g2d.setColor(Color.BLACK);
        g2d.draw(circle);
    }
}