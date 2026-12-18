import java.awt.*;
import java.awt.event.*;

public class AWTEventDemo {
    public static void main(String[] args) {
        Frame f = new Frame("AWT Event Demo");
        f.setLayout(new FlowLayout());

        Button b = new Button("Click Me");
        Checkbox c = new Checkbox("Java");
        Label l = new Label("Welcome");

        b.addActionListener(e -> l.setText("Button Clicked!"));

        c.addItemListener(e -> {
            if (c.getState()) {
                l.setText("Java Selected");
            } else {
                l.setText("Java Deselected");
            }
        });

        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                l.setText("Mouse Entered");
            }
        });

        f.add(b);
        f.add(c);
        f.add(l);

        f.setSize(350, 200);

        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                f.dispose();
            }
        });

        f.setVisible(true);
    }
}
