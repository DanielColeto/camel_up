package es.ucm.camelup.view;

import es.ucm.camelup.logic.events.*;
import es.ucm.camelup.logic.events.Event;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;

import static es.ucm.camelup.properties.GameProperties.DARK_ORANGE;

public class CirculosView extends JPanel implements EventListener {
    private static final Integer ladoCirculo = 50;
	private CamelColor color;
    private boolean relleno;
    private Integer ladoPanel;

    public CirculosView(CamelColor color, boolean relleno, Integer ladoPanel) {
        this.setBackground(DARK_ORANGE);
        this.color = color;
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
        g2d.setColor(Color.gray);
        if (relleno) {
            g2d.setColor(camelColorToColor(color));
        }
        g2d.fill(circle);

        g2d.setStroke(new BasicStroke(2)); // Grosor del borde: 2 píxeles

        g2d.setColor(Color.BLACK);
        g2d.draw(circle);
    }

    @Override
    public void update(Event event) {
        if (event instanceof CamelMovedEvent ce) {
            if (ce.camel.color.equals(color)) {
                this.relleno = false;
                this.validate();
                this.repaint();
            }
        } else if (event instanceof StageEndedEvent) {
            this.relleno = true;
            this.validate();
            this.repaint();
        }
    }
}