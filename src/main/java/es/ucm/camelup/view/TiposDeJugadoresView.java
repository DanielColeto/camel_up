package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Bot;
import es.ucm.camelup.logic.gameObjects.Player;
import es.ucm.camelup.logic.gameObjects.enums.BotLevel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import static es.ucm.camelup.properties.GameProperties.DARK_ORANGE;
import static es.ucm.camelup.properties.GameProperties.LIGHT_ORANGE;

/**
 * Vista para que el usuario elija que usuarios serán bots y cuales personas
 */
public class TiposDeJugadoresView extends JPanel {
    private int num_jugadores;
    private MainView mainView;
    public TiposDeJugadoresView(MainView mainView, int num_jugadores) {
        super(new BorderLayout());
        this.num_jugadores = num_jugadores;
        this.mainView = mainView;
        init();
    }

    private boolean stringABot(String s) {
        if(s == "Jugador") {
            return false;
        }
        else if(s.startsWith("Bot")) {
            return true;
        }
        else {
            return false;
        }
    }

    private BotLevel determinarLevelBot(String s) {
        BotLevel res = null;
        if(s == "Bot EASY") {
            res = BotLevel.EASY;
        }
        else if(s == "Bot MEDIUM") {
            res = BotLevel.MEDIUM;
        }
        else if (s == "Bot HARD"){
            res = BotLevel.HARD;
        }
        return res;
    }

    private void init() {
        JPanel panelSeleccion = new JPanel(new GridLayout(3,1));
        panelSeleccion.setSize(new Dimension(50,50));
        panelSeleccion.setBackground(DARK_ORANGE);
        this.add(panelSeleccion,BorderLayout.CENTER);



        JTextField[] textFields = new JTextField[num_jugadores];
        JComboBox<String>[] comboBoxes = new JComboBox[num_jugadores];

        JPanel avatars= new JPanel(new GridLayout(1,num_jugadores));
        for (Integer i = 0; i < num_jugadores; i++) {
            String imagePath = "/imagenes/jugadores/Jugador " + String.valueOf(i + 1)  + ".png";
            ImageIcon icono = new ImageIcon(getClass().getResource(imagePath));
            Image image = icono.getImage(); // transform it
            Image newimg = image.getScaledInstance(90, 90,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
            icono = new ImageIcon(newimg);  // transform it back

            avatars.add(new JLabel(icono));
        }

        avatars.setBackground(DARK_ORANGE);
        panelSeleccion.add(avatars);

        JPanel selectName= new JPanel(new GridLayout(1,num_jugadores));
        for (Integer i = 0; i < num_jugadores; i++) {

            textFields[i] = new JTextField("Jugador " + (i + 1));
            textFields[i].setBackground(LIGHT_ORANGE);
            selectName.add(textFields[i]);

    		/*
    		JTextField campoNombre = new JTextField("Jugador " + (i + 1));
    		selectName.add(campoNombre);
    		*/
        }
        selectName.setBackground(DARK_ORANGE);
        panelSeleccion.add(selectName);

        JPanel selectBot= new JPanel(new GridLayout(1,num_jugadores));
        selectBot.setBackground(DARK_ORANGE);
        String[] opciones = {"jugador", "bot"};



        for (Integer i = 0; i < num_jugadores; i++) {
    		/*
    		JComboBox<String> comboBox = new JComboBox<>(opciones);
    		selectBot.add(comboBox);
    		*/
            comboBoxes[i] = new JComboBox<>(new String[]{"Jugador", "Bot EASY", "Bot MEDIUM", "Bot HARD"});
            comboBoxes[i].setBackground(LIGHT_ORANGE);
            selectBot.add(comboBoxes[i]);
        }
        panelSeleccion.add(selectBot);

        JPanel panelBotonOk = new JPanel();
        JButton botonOk = new JButton("OK");
        botonOk.setBackground(LIGHT_ORANGE);

        botonOk.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                List<Player> jugadores = new ArrayList<>();

                for (int i = 0; i < num_jugadores; i++) {
                    String texto = textFields[i].getText();
                    String seleccion = (String) comboBoxes[i].getSelectedItem();

                    boolean esBot = stringABot(seleccion);
                    Player jugador_i;
                    if(esBot) {

                        jugador_i = new Bot(texto, i + 1, determinarLevelBot(seleccion));
                    }
                    else {
                        jugador_i = new Player(texto, i + 1);
                    }
                    // Puedes realizar alguna acción con las respuestas aquí
                    jugadores.add(jugador_i);
                }

                mainView.initGame(jugadores);
            }
        });

        panelBotonOk.setBackground(DARK_ORANGE);
        panelBotonOk.add(botonOk);
        this.add(panelBotonOk, BorderLayout.SOUTH);

        this.revalidate();
        this.repaint();
    }
}
