import java.awt.*;
import java.awt.event.*;

public class TextInsertion {
    public static void main(String[] args) {
        Frame f = new Frame("Text Insertion");
        f.setLayout(new BorderLayout());

        TextArea area = new TextArea("Hello World", 8, 30);
        TextField text = new TextField(15);
        TextField position = new TextField(5);
        Button insert = new Button("Insert");
        Label message = new Label("Enter text and position");

        Panel panel = new Panel();
        panel.add(new Label("Text:"));
        panel.add(text);
        panel.add(new Label("Position:"));
        panel.add(position);
        panel.add(insert);

        f.add(area, BorderLayout.CENTER);
        f.add(panel, BorderLayout.NORTH);
        f.add(message, BorderLayout.SOUTH);

        insert.addActionListener(e -> {
            try {
                int pos = Integer.parseInt(position.getText().trim());

                if (pos < 0 || pos > area.getText().length()) {
                    message.setText("Invalid position");
                    return;
                }

                area.insert(text.getText(), pos);
                message.setText("Text inserted successfully!");
            } catch (NumberFormatException ex) {
                message.setText("Enter a valid number");
            }
        });

        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                f.dispose();
            }
        });

        f.setSize(450, 250);
        f.setVisible(true);
    }
}
