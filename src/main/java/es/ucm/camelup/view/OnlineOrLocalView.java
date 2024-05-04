package es.ucm.camelup.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import static es.ucm.camelup.properties.GameProperties.*;

public class OnlineOrLocalView extends JPanel{

    private MainView mainView;
    private WelcomeView welcomeView;
    Color optionHoverColor = LIGHT_ORANGE;
    Color optionNormalColor = Color.BLACK;

    public OnlineOrLocalView(MainView mainView, WelcomeView welcomeView) {
        super(new BorderLayout());
        this.mainView = mainView;
        this.welcomeView = welcomeView;
        init();
    }

    private void init() {
    	this.removeAll();
        this.setBorder(new EmptyBorder(20, 40, 5, 50));
        this.setBackground(DARK_ORANGE);
        this.setPreferredSize(new Dimension(500, 250));

        JPanel buttonMenu = new JPanel(new GridLayout(2,1));
        buttonMenu.add(localOption());
        buttonMenu.add(onlineOption());

        buttonMenu.setBackground(DARK_ORANGE);
        
        this.add(buttonMenu, BorderLayout.CENTER);
        this.revalidate();
        this.repaint();
    }

    private JLabel localOption() {
        JLabel lbl = new JLabel("LOCAL");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                panelSelectNumeroDeJugadores();
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lbl.setForeground(optionHoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lbl.setForeground(optionNormalColor);
            }
        });

        return lbl;
    }

    private JLabel onlineOption() {
        JLabel lbl = new JLabel("EN LINEA");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // acción al hacer click
                showOnlineView();
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lbl.setForeground(optionHoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lbl.setForeground(optionNormalColor);
            }
        });

        return lbl;
    }

    private void showOnlineView() {
        this.setBorder(new EmptyBorder(20, 40, 5, 50));
        OnlineView panel = new OnlineView(mainView);
        welcomeView.toNextCard(panel);
        welcomeView.backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                panel.closeConnections();
                welcomeView.backBtn.removeActionListener(this);
            }
        });
    }

    
    private void panelSelectNumeroDeJugadores() {
    	this.setBorder(new EmptyBorder(10, 20, 20, 20));
        welcomeView.toNextCard(new SelectNumJugView(mainView, welcomeView));
    }
}
