import java.awt.*;
import java.awt.event.*;

public class CalculatorDemo {
    public static void main(String[] args) {

        Frame frame = new Frame("Calculator");
        frame.setLayout(new GridLayout(5, 2, 10, 10));

        TextField first = new TextField();
        TextField second = new TextField();
        TextField result = new TextField();

        result.setEditable(false);

        Button add = new Button("Add");
        Button subtract = new Button("Subtract");
        Button multiply = new Button("Multiply");
        Button divide = new Button("Divide");

        frame.add(new Label("First Number"));
        frame.add(first);

        frame.add(new Label("Second Number"));
        frame.add(second);

        frame.add(add);
        frame.add(subtract);

        frame.add(multiply);
        frame.add(divide);

        frame.add(new Label("Result"));
        frame.add(result);

        ActionListener listener = e -> {
            try {
                double a = Double.parseDouble(first.getText());
                double b = Double.parseDouble(second.getText());
                double answer;

                if (e.getSource() == add) {
                    answer = a + b;

                } else if (e.getSource() == subtract) {
                    answer = a - b;

                } else if (e.getSource() == multiply) {
                    answer = a * b;

                } else {
                    if (b == 0) {
                        result.setText("Cannot divide by zero");
                        return;
                    }

                    answer = a / b;
                }

                result.setText(String.valueOf(answer));

            } catch (NumberFormatException ex) {
                result.setText("Invalid input");
            }
        };

        add.addActionListener(listener);
        subtract.addActionListener(listener);
        multiply.addActionListener(listener);
        divide.addActionListener(listener);

        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });

        frame.setSize(400, 250);
        frame.setVisible(true);
    }
}
