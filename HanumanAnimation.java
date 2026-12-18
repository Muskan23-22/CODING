import javax.swing.*;
import java.awt.*;

public class HanumanAnimation extends JPanel {

    int stage = 0;

    HanumanAnimation() {
        Timer timer = new Timer(800, e -> {
            stage++;
            if (stage > 7) {
                ((Timer)e.getSource()).stop();
            }
            repaint();
        });
        timer.start();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        setBackground(new Color(255, 239, 190));

        // Golden background circle
        g2.setColor(Color.ORANGE);
        g2.fillOval(155, 30, 290, 290);

        // Stage 1: Face
        if (stage >= 1) {
            g2.setColor(new Color(180, 70, 20));
            g2.fillOval(220, 90, 160, 180);

            g2.setColor(Color.BLACK);
            g2.fillOval(260, 155, 15, 15);
            g2.fillOval(325, 155, 15, 15);

            g2.setColor(Color.WHITE);
            g2.drawArc(270, 180, 60, 40, 200, 140);
        }

        // Stage 2: Crown
        if (stage >= 2) {
            g2.setColor(new Color(255, 190, 0));
            int[] x = {220, 250, 270, 300, 330, 350, 380};
            int[] y = {110, 45, 85, 30, 85, 45, 110};
            g2.fillPolygon(x, y, 7);
        }

        // Stage 3: Body
        if (stage >= 3) {
            g2.setColor(new Color(190, 70, 20));
            g2.fillOval(190, 270, 220, 260);

            g2.setColor(new Color(255, 190, 0));
            g2.fillOval(210, 290, 180, 210);
        }

        // Stage 4: Arms
        if (stage >= 4) {
            g2.setColor(new Color(180, 70, 20));
            g2.setStroke(new BasicStroke(25));
            g2.drawLine(220, 320, 110, 240);
            g2.drawLine(390, 320, 480, 240);

            // Legs
            g2.drawLine(250, 490, 210, 620);
            g2.drawLine(350, 490, 390, 620);
        }

        // Stage 5: Gada
        if (stage >= 5) {
            g2.setColor(new Color(180, 110, 0));
            g2.setStroke(new BasicStroke(12));
            g2.drawLine(470, 170, 490, 500);

            g2.setColor(Color.ORANGE);
            g2.fillOval(440, 120, 70, 70);
        }

        // Stage 6: Tail
        if (stage >= 6) {
            g2.setColor(new Color(180, 70, 20));
            g2.setStroke(new BasicStroke(12));
            g2.drawArc(340, 390, 170, 180, 0, 250);
        }

        // Stage 7: Final details
        if (stage >= 7) {
            g2.setColor(Color.RED);
            g2.fillRect(275, 145, 50, 8);

            g2.setColor(new Color(180, 100, 0));
            g2.setFont(new Font("Serif", Font.BOLD, 28));
            g2.drawString("JAI SHREE RAM", 205, 680);
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Hanuman Ji Drawing");
        frame.add(new HanumanAnimation());
        frame.setSize(620, 750);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}