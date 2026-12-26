import javax.swing.*;
import java.awt.*;

public class Calculator extends JFrame {
    JTextField screen = new JTextField();
    double num = 0;
    String op = "";
    boolean fresh = true;

    Calculator() {
        setTitle("Calculator");
        setSize(340, 460);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        screen.setEditable(false);
        screen.setHorizontalAlignment(JTextField.RIGHT);
        screen.setFont(new Font("Arial", Font.BOLD, 30));
        add(screen, BorderLayout.NORTH);

        JPanel p = new JPanel(new GridLayout(5, 4, 8, 8));
        p.setBackground(new Color(235, 243, 255));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] keys = {"C", "DEL", "/", "*",
                         "7", "8", "9", "-",
                         "4", "5", "6", "+",
                         "1", "2", "3", "=",
                         "0", "00", ".", "%"};

        for (String k : keys) {
            JButton b = new JButton(k);
            b.setFont(new Font("Arial", Font.BOLD, 20));
            b.setBackground(new Color(25, 75, 145));
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.addActionListener(e -> press(k));
            p.add(b);
        }

        add(p, BorderLayout.CENTER);
        screen.setText("0");
        setVisible(true);
    }

    void press(String k) {
        String s = screen.getText();

        try {
            if (k.equals("C")) {
                num = 0; op = ""; fresh = true;
                screen.setText("0");
            } else if (k.equals("DEL")) {
                screen.setText(s.length() > 1
                    ? s.substring(0, s.length()-1) : "0");
            } else if ("+-*/=%".contains(k)) {
                double n = Double.parseDouble(s);

                if (k.equals("%")) {
                    screen.setText(String.valueOf(n / 100));
                    fresh = true;
                    return;
                }

                if (!op.isEmpty() && !fresh) {
                    switch (op) {
                        case "+": n = num + n; break;
                        case "-": n = num - n; break;
                        case "*": n = num * n; break;
                        case "/":
                            if (n == 0) throw new ArithmeticException();
                            n = num / n; break;
                    }
                }

                screen.setText(n == (long)n
                    ? String.valueOf((long)n) : String.valueOf(n));
                num = n;
                op = k.equals("=") ? "" : k;
                fresh = true;
            } else {
                if (k.equals(".") && !fresh && s.contains(".")) return;
                screen.setText(fresh || s.equals("0")
                    ? (k.equals(".") ? "0." : k) : s + k);
                fresh = false;
            }
        } catch (Exception e) {
            screen.setText("Error");
            num = 0; op = ""; fresh = true;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Calculator::new);
    }
}