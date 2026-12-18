import java.awt.*;
import java.awt.event.*;

public class ButtonDemo {
    public static void main(String[] args) {

        Frame frame = new Frame("Button Event Demo");
        Button button = new Button("Click Me");
        Label label = new Label("Welcome", Label.CENTER);

        frame.setLayout(new FlowLayout());

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                label.setText("Welcome to Java Programming!");
            }
        });

        frame.add(button);
        frame.add(label);

        frame.setSize(400, 200);

        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });

        frame.setVisible(true);
    }
}
