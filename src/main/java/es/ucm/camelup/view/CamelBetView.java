package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import static es.ucm.camelup.properties.GameProperties.DEFAULT_CAMELS;

public class CamelBetView extends JDialog implements MouseListener {

    private CamelColor selColor;

    public CamelColor showView(String title) {
        init();
        this.setSize(new Dimension(500, 350));
        this.setLocationRelativeTo(null);
        this.setTitle(title);
        setModal(true);
        setVisible(true);

        return selColor;
    }

    private void init() {

        JPanel camelList = new JPanel(new FlowLayout(FlowLayout.CENTER));
        for (CamelColor color: DEFAULT_CAMELS) {
            JPanel cam = new CamelView(new Camel(color));
            cam.addMouseListener(this);
            cam.setPreferredSize(new Dimension(70, 70));
            camelList.add(cam);
        }
        JLabel title = new JLabel("SELECCIONE CAMELLO A APOSTAR");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        this.add(title, BorderLayout.NORTH);
        this.add(camelList, BorderLayout.CENTER);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        selColor = ((CamelView) e.getSource()).camello.color;
        setVisible(false);
        dispose();
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
