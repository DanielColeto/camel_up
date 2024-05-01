package es.ucm.camelup.view;

import es.ucm.camelup.logic.events.Event;
import es.ucm.camelup.logic.events.EventListener;
import es.ucm.camelup.logic.events.StageEndedEvent;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static es.ucm.camelup.properties.GameProperties.FONT_FAMILY;

public class RondaView extends JPanel implements EventListener {
    // Muestra ronda actual
    JLabel label;
    public RondaView(Integer stage) {
        super(new BorderLayout());
        //setBackground(new Color(0,0,0,0));
        //setBounds(GameProperties.dim.width / 2 - 50,0,100,100);
        setPreferredSize(new Dimension(100, 50));
        addLabel(stage);
    }
    private void addLabel(Integer stage) {
        label = new JLabel("RONDA " + stage.toString());
        label.setPreferredSize(new Dimension(20, 10));
        label.setFont(new Font(FONT_FAMILY, Font.TYPE1_FONT, 24));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        this.add(label, BorderLayout.CENTER);
    }
    @Override
    public void update(Event event) {
        if (event instanceof StageEndedEvent se) {
            setNewRoundWithTimer(se.stage);
        }
    }

    int numIter;
    private void setNewRoundWithTimer(Integer stage) {
        String fullText = "RONDA " + stage;
        label.setText("");
        Timer timer = new Timer(100, null);
        numIter = 0;
        timer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (numIter % 2 == 0) {
                    label.setText(fullText);
                } else {
                    label.setText("");
                }
                numIter++;
                if (numIter >= 10) {
                    label.setText(fullText);
                    timer.stop();
                }
                label.revalidate();
                label.repaint();
            }
        });
        timer.start();
    }
}
