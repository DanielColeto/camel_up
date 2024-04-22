package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.properties.GameProperties;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;

import static es.ucm.camelup.properties.GameProperties.CAMEL_IMAGES_FOLDER;
import static es.ucm.camelup.properties.GameProperties.NUM_CELLS_PAGE;


public class CamelView extends JPanel {
	public Camel camello;
	int altura;
	boolean invertir;
	int panelHeight = GameProperties.CELL_SIZE / 3; // no cambia la altura
	public CamelView(Camel camello) {
		this.camello = camello;
		setBackground(new Color(0, 0, 0, 0)); // Fondo del CamelView transparente
	}
	
	public CamelView(Camel camello, int altura) {
		this.camello = camello;
		this.altura = altura;
		this.invertir = camello.getPosition() / NUM_CELLS_PAGE == 0; // si está en primera fila, va hacia la derecha (invertir)
		setBackground(new Color(0, 0, 0, 0)); // Fondo del CamelView transparente
		setBounds(5,
				GameProperties.CELL_SIZE - 30 - altura * 30, GameProperties.CELL_SIZE / 2,
				GameProperties.CELL_SIZE / 3 );
	}
	
	public CamelView(Camel camello, int altura, boolean winner) {
		this.camello = camello;
		this.altura = altura;
		int xBound = winner ? 40 : 175;
		this.invertir = !winner;
		setBackground(new Color(0, 0, 0, 0)); // Fondo del CamelView transparente
		setBounds(xBound, 50, GameProperties.CELL_SIZE / 2,
				GameProperties.CELL_SIZE / 3 );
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

	public void resizeCell(int parWidth, int parHeight) {
		this.setBounds(5, parHeight - panelHeight - altura * 30 - 20, parWidth, panelHeight);
	}
    
    
    private ImagenTransformacion escalarEInvertirImagen() {
    	Image camelloImage;
    	if (altura > 0) {
			camelloImage = new ImageIcon(getClass().getResource(CAMEL_IMAGES_FOLDER + camello.color.fileNameArriba)).getImage();
    	}
    	else {
			camelloImage = new ImageIcon(getClass().getResource(CAMEL_IMAGES_FOLDER + camello.color.fileNameSuelo)).getImage();
    	}
    	
    	
    	int anchoOriginal = camelloImage.getWidth(this);
        int altoOriginal = camelloImage.getHeight(this);

    	double escalaX = 0.25; // Puedes ajustar el factor de escala según tus necesidades
        double escalaY = 0.25; // Puedes ajustar el factor de escala según tus necesidades

        AffineTransform transformacion = AffineTransform.getScaleInstance(escalaX, escalaY);

		if (invertir) {
			// Invierte horizontalmente
			transformacion.concatenate(AffineTransform.getScaleInstance(-1, 1));
			transformacion.concatenate(AffineTransform.getTranslateInstance(-anchoOriginal, 0));
		}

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