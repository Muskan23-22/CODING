import javax.swing.*;
import java.awt.*;

public class Hanuman extends JFrame {

    ImageIcon image;

    Hanuman() {
        setTitle("Jai Shree Hanuman Ji");
        setSize(600, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        image = new ImageIcon("hanuman.jpg");

        JLabel label = new JLabel(image);
        label.setHorizontalAlignment(JLabel.CENTER);

        add(label);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Hanuman();
    }
}