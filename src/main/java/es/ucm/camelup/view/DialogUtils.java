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

    /**
     * Muestra ventana modal para confirmar la accion
     * @param text el texto de la pregunta
     * @param title el titulo de la ventana
     * @return true si el usuario ha elegido que sí, false si ha elegido que no
     */
    public static boolean showConfirmDialog(String text, String title) {
        Object[] options = {"SI", "NO"};
        int confirm = JOptionPane.showOptionDialog(null,
                text,
                title,
                JOptionPane.YES_NO_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,     //do not use a custom Icon
                options,  //the titles of buttons
                options[0]);
        return confirm == JOptionPane.YES_OPTION;
    }

    /**
     * Muestra ventana modal para introducir un valor
     * @param text el texto de la pregunta
     * @return true si el usuario ha elegido que sí, false si ha elegido que no
     */
    public static String showInputDialog(String text, String title, String defaultValue) {

        String input = (String) JOptionPane.showInputDialog(null,
                text,
                title,
                JOptionPane.PLAIN_MESSAGE,
                null,     //do not use a custom Icon
                null,
                defaultValue);
        return input;
    }
}
