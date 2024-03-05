package es.ucm.camelup.view;

import javax.swing.*;
import java.awt.*;

public class ActionsView extends JPanel {
    /**
     * Representa la vista encargada de mostrar las acciones
     */

    public ActionsView() {
        init();
    }
    private void init() {
        this.setPreferredSize(new Dimension(500, 350));
        this.setBorder(BorderFactory.createLineBorder(Color.black));
        this.setBackground(new Color(250,235,190));
        JButton tirarDadoBtn = new JButton("Tirar dado");
        this.add(tirarDadoBtn);
    }
}
