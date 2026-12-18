import javax.swing.*;
import java.awt.FlowLayout;

public class SwingDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Swing Demo");
            f.setLayout(new FlowLayout());

            JButton b = new JButton("Click Me");
            JLabel l = new JLabel("Welcome");
            JTextField t = new JTextField(10);

            b.addActionListener(e ->
                l.setText("Hello " + t.getText())
            );

            f.add(t);
            f.add(b);
            f.add(l);

            f.setSize(350, 200);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setVisible(true);
        });
    }
}
