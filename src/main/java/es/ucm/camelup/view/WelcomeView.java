package es.ucm.camelup.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;

import static es.ucm.camelup.properties.GameProperties.*;
import static es.ucm.camelup.view.DialogUtils.showDialog;

public class WelcomeView extends JPanel {
    /**
     * La vista para la pantall de inicio(de bienvenida)
     * Permite empezar el juego
     */
    private MainView mainView;
    Color optionHoverColor = Color.GRAY;
    Color optionNormalColor = Color.BLACK;
    // para poder volver atrás
    private static final JPanel cards = new JPanel(new CardLayout());
    int currViewIndex = 0;
    public JButton backBtn;

    public WelcomeView(MainView mainView) {
        super(new BorderLayout());
        cards.removeAll();
        this.mainView = mainView; // para mostrar el tablero despues de pulsar jugar
        init();
    }

    private void init() {
        this.setPreferredSize(new Dimension(500, 250));
        this.setOpaque(false);
        cards.setOpaque(false);
        // Añade las partes visuales de la ventana

        // Titulo

        JLabel titleLabel = new JLabel(GAME_TITLE);
        titleLabel.setPreferredSize(new Dimension(500, 50));
        titleLabel.setFont(new Font(FONT_FAMILY, Font.PLAIN, 32));
        // Centramos
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel buttonMenu = new JPanel(new GridLayout(5,1));
        buttonMenu.add(titleLabel);
        buttonMenu.add(playOption());
        buttonMenu.add(loadOption());
        buttonMenu.add(rulesOption());
        buttonMenu.add(settingsOption());

        buttonMenu.setOpaque(false);
        cards.add(buttonMenu);
        this.add(cards, BorderLayout.CENTER);

        // acción de vuelta atrás
        backBtn = new JButton("VOLVER");
        backBtn.setVisible(false);
        JPanel bar = new JPanel(new BorderLayout());
        bar.setOpaque(false);
        bar.add(backBtn, BorderLayout.WEST);
        bar.setBorder(new EmptyBorder(0,50,20,0));
        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                cards.remove(cards.getComponent(currViewIndex));
                ((CardLayout) cards.getLayout()).last(cards);
                currViewIndex--;
                validateBackBtn();
            }
        });
        this.add(bar, BorderLayout.SOUTH);
    }

    private void validateBackBtn() {
        backBtn.setVisible(currViewIndex > 0);
    }

    private JLabel playOption() {
        JLabel lbl = new JLabel("NUEVA PARTIDA");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
            	showOnlineOrLocalView();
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

    private JLabel loadOption() {
        JLabel lbl = new JLabel("CARGAR PARTIDA");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // acción al hacer click
                showLoadView();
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

    private JLabel rulesOption() {
        JLabel lbl = new JLabel("REGLAS");
        lbl.setForeground(optionNormalColor);

        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    File pdfFile = new File(getClass().getResource("/Reglas/Reglas.pdf").toURI());
                    if (pdfFile.exists()) {
                        Desktop.getDesktop().open(pdfFile);
                    } else {
                        System.out.println("El archivo no existe.");
                        // Puedes mostrar un mensaje de error al usuario aquí
                    }
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                } catch (URISyntaxException ex) {
                    throw new RuntimeException(ex);
                }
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

    public void toNextCard(Component component) {
        // para poder volver atras
        cards.add(component);

        CardLayout cl = (CardLayout) cards.getLayout();
        cl.next(cards);
        currViewIndex++;
        validateBackBtn();

        this.revalidate();
        this.repaint();
    }

    private void showOnlineOrLocalView() {
        this.setBorder(new EmptyBorder(20, 40, 5, 50));

        toNextCard(new OnlineOrLocalView(mainView, this));
    }
    
    private void showLoadView() {
        this.setBorder(new EmptyBorder(20, 40, 5, 50));
        toNextCard(new LoadGameView(this));
    }

    public void loadSelectedGame(String fileName) {
        try {
            mainView.loadGame(fileName);
        } catch (IOException ex) {
            showDialog("Error al cargar la partida " + fileName, "ERROR");
        }
    }

    private JLabel settingsOption() {
        JLabel lbl = new JLabel("AJUSTES");
        lbl.setForeground(optionNormalColor);
        lbl.setFont(new Font(FONT_FAMILY, Font.PLAIN, 22));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setPreferredSize(new Dimension(100, 50));
        lbl.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
            	toNextCard(new AudioSettingsView(mainView));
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
}
