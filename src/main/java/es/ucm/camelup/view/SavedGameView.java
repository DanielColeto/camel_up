package es.ucm.camelup.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import static es.ucm.camelup.properties.GameProperties.*;

public class SavedGameView extends JPanel {
    public JButton slot;
    public JButton deleteBtn;
    public JButton editBtn;
    public SavedGameView(boolean enabled, String gameAlias, Instant instant) {
        super(new BorderLayout());
        this.setBackground(DARK_ORANGE);
        init(enabled, gameAlias, instant);
    }

    private void init(boolean enabled, String gameAlias, Instant instant) {
        slot = new JButton();
        this.add(slot, BorderLayout.CENTER);
        slot.setEnabled(enabled);
        slot.setFont(new Font(FONT_FAMILY, Font.PLAIN, 16));
        String slotInfo = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy").withZone(ZoneId.systemDefault()).format(instant);
        slot.setText(gameAlias + " - " + slotInfo);
        String imagePath = "/imagenes/auxiliares/modificacion/edit.png";
        ImageIcon icono = new ImageIcon(getClass().getResource(imagePath));
        Image image = icono.getImage(); // transform it
        Image newimg = image.getScaledInstance(20, 20,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
        icono = new ImageIcon(newimg);  // transform it back

        JPanel btnContainer = new JPanel(new FlowLayout());
        editBtn = new JButton(icono);
        editBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

            }
        });
        btnContainer.add(editBtn);
        imagePath = "/imagenes/auxiliares/modificacion/trash.png";
        icono = new ImageIcon(getClass().getResource(imagePath));
        image = icono.getImage(); // transform it
        newimg = image.getScaledInstance(20, 20,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
        icono = new ImageIcon(newimg);  // transform it back
        deleteBtn = new JButton(icono);

        btnContainer.setBackground(DARK_ORANGE);
        btnContainer.add(deleteBtn);
        this.add(btnContainer, BorderLayout.EAST);

    }
}
