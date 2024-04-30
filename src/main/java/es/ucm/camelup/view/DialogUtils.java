package es.ucm.camelup.view;

import javax.swing.*;

public class DialogUtils {
    public static void showDialog(String text, String title) {
        JDialog d = new JDialog();
        d.setSize(300, 100);
        d.setLocationRelativeTo(null);
        // para poder mostrar texto multilinea
        JTextArea textArea = new JTextArea(2, 20);
        textArea.setText(text);
        textArea.setWrapStyleWord(true);
        textArea.setLineWrap(true);
        textArea.setOpaque(false);
        textArea.setEditable(false);
        textArea.setFocusable(false);
        textArea.setBackground(UIManager.getColor("Label.background"));
        textArea.setFont(UIManager.getFont("Label.font"));
        textArea.setBorder(UIManager.getBorder("Label.border"));
        d.add(textArea);
        d.setModal(true);
        d.setTitle(title);
        d.setVisible(true);
    }
}
