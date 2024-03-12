package es.ucm.camelup.view;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;

import javax.swing.ImageIcon;
import javax.swing.JPanel;
import java.awt.geom.GeneralPath;

import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;



public class CamelPaint extends JPanel {
	Camel camello;
	
	public CamelPaint(Camel camello) {
		this.camello = camello;
	}
	
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        //Obtenemos la imagen y la transformación.
        ImagenTransformacion imagenProcesada = escalarEInvertirImagen();
        //Pintamos
        g2d.drawImage(imagenProcesada.getImage(), imagenProcesada.getTransformation(), this);
        
    }
    
    
    
    private ImagenTransformacion escalarEInvertirImagen() {
    	
    	//String imagePath = camello.color.getPath_abajo();
    	
    	Image camelloImage;
    	if (camello.altura > 0) {
        	camelloImage = new ImageIcon(camello.color.getPath_arriba()).getImage();

    	}
    	else {
        	camelloImage = new ImageIcon(camello.color.getPath_abajo()).getImage();

    	}
    	
    	
    	int anchoOriginal = camelloImage.getWidth(this);
        int altoOriginal = camelloImage.getHeight(this);

    	double escalaX = 0.25; // Puedes ajustar el factor de escala según tus necesidades
        double escalaY = 0.25; // Puedes ajustar el factor de escala según tus necesidades

        AffineTransform transformacion = AffineTransform.getScaleInstance(escalaX, escalaY);

        // Invierte horizontalmente
        transformacion.concatenate(AffineTransform.getScaleInstance(-1, 1));
        transformacion.concatenate(AffineTransform.getTranslateInstance(-anchoOriginal, 0));

        // Crear una imagen transformada
        return new ImagenTransformacion(camelloImage, transformacion);
    }
    
    
    //Clase interna para devolver dos elementos en un mismo resultado. Objetivo: tuple<> de c++.
    private class ImagenTransformacion {
    	private Image im;
    	private AffineTransform tr;
    	public ImagenTransformacion(Image im, AffineTransform tr) {
    		this.im = im;
    		this.tr = tr;
    	}
    	public Image getImage() {
    		return this.im;
    	}
    	
    	public AffineTransform getTransformation() {
    		return this.tr;
    	}
    }
    
}