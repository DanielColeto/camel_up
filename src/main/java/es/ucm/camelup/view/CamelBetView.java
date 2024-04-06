package es.ucm.camelup.view;

import es.ucm.camelup.logic.gameObjects.Bet;
import es.ucm.camelup.logic.gameObjects.Camel;
import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import static es.ucm.camelup.properties.GameProperties.DEFAULT_CAMELS;

public class CamelBetView extends JDialog implements MouseListener {

    private Bet bet;
    private boolean isGameBet; // si la apuesta es por partida

    public Bet showView(String title, boolean isGameBet) {
        this.bet = new Bet();
        this.isGameBet = isGameBet;
        init();
        this.setSize(new Dimension(500, 350));
        this.setLocationRelativeTo(null);
        this.setTitle(title);
        setModal(true);
        setVisible(true);

        return bet;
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

    private void showWinLoseSelection(CamelView selectedCamel) {
        JPanel camelPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        camelPanel.add(selectedCamel);

        JButton win = new JButton("GANARÁ");
        JButton lose = new JButton("PERDERÁ");
        win.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                bet.forWin = true;
                setVisible(false);
                dispose();
            }
        });

        lose.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                bet.forWin = false;
                setVisible(false);
                dispose();
            }
        });
        JPanel container = new JPanel(new BorderLayout());
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.add(win);
        btnPanel.add(lose);

        container.add(camelPanel, BorderLayout.NORTH);
        container.add(btnPanel, BorderLayout.CENTER);
        this.setContentPane(container);

    }

    private void selectCamel(MouseEvent e) {
        CamelView cView = ((CamelView) e.getSource());
        bet.camelColor = cView.camello.color;
        if (isGameBet) {
            // Si es apuesta por partida
            showWinLoseSelection(cView);
        } else {
            dispose();
        }
        this.repaint();
        this.revalidate();
    }
    @Override
    public void mouseClicked(MouseEvent e) {
        selectCamel(e);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        selectCamel(e);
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
