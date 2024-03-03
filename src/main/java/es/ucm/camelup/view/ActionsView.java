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
        this.setPreferredSize(new Dimension(500, 300));
        this.setBorder(BorderFactory.createLineBorder(Color.black));
    }
}
