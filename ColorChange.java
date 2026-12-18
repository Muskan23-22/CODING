import java.awt.*;
import java.awt.event.*;

public class ColorChange {
    public static void main(String[] args) {

        Frame frame = new Frame("Color Change Demo");
        frame.setLayout(new FlowLayout());

        Button red = new Button("Red");
        Button green = new Button("Green");
        Button blue = new Button("Blue");

        red.addActionListener(e -> {
            frame.setBackground(Color.RED);
        });

        green.addActionListener(e -> {
            frame.setBackground(Color.GREEN);
        });

        blue.addActionListener(e -> {
            frame.setBackground(Color.BLUE);
        });

        frame.add(red);
        frame.add(green);
        frame.add(blue);

        frame.setSize(400, 300);

        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });

        frame.setVisible(true);
    }
}
