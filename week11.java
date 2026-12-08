import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class week11 extends JFrame {

    private TrafficLightPanel lightPanel;
    private JButton btnRestart;
    private JLabel statusLabel;

    public week11() {
        setTitle("Traffic Light Controller");
        setSize(280, 430);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        lightPanel = new TrafficLightPanel();
        btnRestart = new JButton("Restart");
        statusLabel = new JLabel("Durum: Kirmizi (10s)", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(statusLabel, BorderLayout.NORTH);
        bottomPanel.add(btnRestart, BorderLayout.SOUTH);

        add(lightPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        btnRestart.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lightPanel.restart();
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    class TrafficLightPanel extends JPanel {
        
        private int state = 0; 
        private int counter = 0;
        private Timer timer;

        public TrafficLightPanel() {
            timer = new Timer(1000, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    counter++;

                    if (state == 0) {
                        statusLabel.setText("Durum: Kirmizi (" + (10 - counter) + "s)");
                        if (counter >= 10) {
                            state = 1;
                            counter = 0;
                            statusLabel.setText("Durum: Sari (3s)");
                        }
                    } else if (state == 1) {
                        statusLabel.setText("Durum: Sari (" + (3 - counter) + "s)");
                        if (counter >= 3) {
                            state = 2;
                            counter = 0;
                            statusLabel.setText("Durum: Yesil (7s)");
                        }
                    } else if (state == 2) {
                        statusLabel.setText("Durum: Yesil (" + (7 - counter) + "s)");
                        if (counter >= 7) {
                            state = 0;
                            counter = 0;
                            statusLabel.setText("Durum: Kirmizi (10s)");
                        }
                    }

                    repaint();
                }
            });
            timer.start();
        }

        public void restart() {
            timer.stop();
            state = 0;
            counter = 0;
            statusLabel.setText("Durum: Kirmizi (10s)");
            repaint();
            timer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            g.setColor(Color.BLACK);
            g.fillRect(85, 15, 100, 260);

            Color redColor = (state == 0) ? Color.RED : new Color(80, 0, 0);
            Color yellowColor = (state == 1) ? Color.YELLOW : new Color(80, 80, 0);
            Color greenColor = (state == 2) ? Color.GREEN : new Color(0, 80, 0);

            g.setColor(redColor);
            g.fillOval(105, 35, 60, 60);

            g.setColor(yellowColor);
            g.fillOval(105, 115, 60, 60);

            g.setColor(greenColor);
            g.fillOval(105, 195, 60, 60);
        }
    }

    public static void main(String[] args) {
        new week11();
    }
}