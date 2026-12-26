import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

class Account {
    String name, number, pin;
    double balance;
    ArrayList<String> history = new ArrayList<>();

    Account(String n, String a, String p, double b) {
        name = n; number = a; pin = p; balance = b;
    }
}

public class BankSystem extends JFrame {
    ArrayList<Account> accounts = new ArrayList<>();
    Account current;
    CardLayout cards = new CardLayout();
    JPanel main = new JPanel(cards);
    Color blue = new Color(25, 75, 145);
    Color light = new Color(235, 243, 255);
    JLabel welcome, balance;
    String file = "bankdata.txt";

    BankSystem() {
        setTitle("Banking Management System");
        setSize(850, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        load();
        home(); create(); login(); dashboard();
        add(main);
        showPage("home");
        setVisible(true);
    }

    void showPage(String s) { cards.show(main, s); }

    JPanel page(String s) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(light);
        main.add(p, s);
        return p;
    }

    void row(JPanel p, Component c, int y) {
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.gridy = y;
        g.insets = new Insets(8, 10, 8, 10);
        p.add(c, g);
    }

    JLabel title(String s) {
        JLabel l = new JLabel(s, JLabel.CENTER);
        l.setFont(new Font("Arial", Font.BOLD, 28));
        l.setForeground(blue);
        return l;
    }

    JButton button(String s, Runnable r) {
        JButton b = new JButton(s);
        b.setFont(new Font("Arial", Font.BOLD, 16));
        b.setBackground(blue);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.addActionListener(e -> r.run());
        return b;
    }

    void btn(JPanel p, String s, int y, Runnable r) {
        JButton b = button(s, r);
        b.setPreferredSize(new Dimension(280, 45));
        row(p, b, y);
    }

    JTextField field(JPanel p, String s, JTextField f, int y) {
        JPanel line = new JPanel();
        line.setBackground(light);
        JLabel l = new JLabel(s);
        l.setPreferredSize(new Dimension(155, 25));
        f.setColumns(20);
        line.add(l); line.add(f);
        row(p, line, y);
        return f;
    }

    void msg(String s) { JOptionPane.showMessageDialog(this, s); }
    String input(String s) { return JOptionPane.showInputDialog(this, s); }
    String money(double b) { return String.format("Rs. %.2f", b); }

    Account find(String n) {
        for (Account a : accounts)
            if (a.number.equals(n)) return a;
        return null;
    }

    void home() {
        JPanel p = page("home");
        row(p, title("BluePeak BANK"), 0);
        JLabel l = new JLabel("BANKING MANAGEMENT SYSTEM");
        l.setFont(new Font("Arial", Font.BOLD, 20));
        row(p, l, 1);
        btn(p, "CREATE NEW ACCOUNT", 2, () -> showPage("create"));
        btn(p, "LOGIN", 3, () -> showPage("login"));
    }

    void create() {
        JPanel p = page("create");
        row(p, title("CREATE NEW ACCOUNT"), 0);
        JTextField n = field(p, "Customer Name:", new JTextField(), 1);
        JTextField a = field(p, "Account Number:", new JTextField(), 2);
        JPasswordField pin = new JPasswordField(), cp = new JPasswordField();
        field(p, "Create 4 Digit PIN:", pin, 3);
        field(p, "Confirm PIN:", cp, 4);
        JTextField d = field(p, "Initial Deposit:", new JTextField(), 5);

        btn(p, "CREATE ACCOUNT", 6, () -> {
            try {
                String name = n.getText().trim(), num = a.getText().trim();
                String k = new String(pin.getPassword());
                double b = Double.parseDouble(d.getText());

                if (name.isEmpty() || name.contains("|") || !num.matches("[0-9]+")
                    || find(num) != null || !k.matches("[0-9]{4}")
                    || !k.equals(new String(cp.getPassword()))
                    || !Double.isFinite(b) || b < 0) {
                    msg("Invalid Details!");
                    return;
                }

                Account acc = new Account(name, num, k, b);
                acc.history.add("Account Created | " + money(b));
                accounts.add(acc);
                save();
                msg("Account Created Successfully!");
                n.setText(""); a.setText(""); pin.setText("");
                cp.setText(""); d.setText("");
                showPage("login");
            } catch (NumberFormatException e) { msg("Invalid Deposit!"); }
        });
        btn(p, "BACK", 7, () -> showPage("home"));
    }

    void login() {
        JPanel p = page("login");
        row(p, title("CUSTOMER LOGIN"), 0);
        JTextField n = field(p, "Account Number:", new JTextField(), 1);
        JPasswordField pin = new JPasswordField();
        field(p, "Enter PIN:", pin, 2);
        btn(p, "LOGIN", 3, () -> {
            Account a = find(n.getText().trim());
            if (a != null && a.pin.equals(new String(pin.getPassword()))) {
                current = a;
                n.setText(""); pin.setText("");
                update(); showPage("dashboard");
            } else msg("Invalid Account Number or PIN!");
        });
        btn(p, "BACK", 4, () -> showPage("home"));
    }

    void update() {
        welcome.setText("WELCOME " + current.name);
        balance.setText("Available Balance: " + money(current.balance));
    }

    void dashboard() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(light);
        JPanel top = new JPanel(new GridLayout(2, 1));
        top.setBackground(light);
        welcome = title("WELCOME");
        balance = new JLabel("", JLabel.CENTER);
        balance.setFont(new Font("Arial", Font.BOLD, 22));
        top.add(welcome); top.add(balance);
        p.add(top, BorderLayout.NORTH);

        JPanel menu = new JPanel(new GridLayout(4, 2, 15, 15));
        menu.setBackground(light);
        menu.setBorder(BorderFactory.createEmptyBorder(35, 60, 35, 60));
        menu.add(button("CHECK BALANCE", () -> msg(money(current.balance))));
        menu.add(button("DEPOSIT MONEY", () -> transact(1)));
        menu.add(button("WITHDRAW MONEY", () -> transact(2)));
        menu.add(button("TRANSFER MONEY", () -> transact(3)));
        menu.add(button("ACCOUNT DETAILS", () -> msg("Name: " + current.name
            + "\nAccount: " + current.number + "\nBalance: " + money(current.balance))));
        menu.add(button("TRANSACTION HISTORY", () -> msg(String.join("\n", current.history))));
        menu.add(button("LOGOUT", () -> { current = null; showPage("home"); }));
        menu.add(button("EXIT", () -> System.exit(0)));
        p.add(menu, BorderLayout.CENTER);
        main.add(p, "dashboard");
    }

    void transact(int type) {
        Account receiver = null;
        if (type == 3) {
            String n = input("Enter Receiver Account Number:");
            if (n == null) return;
            receiver = find(n.trim());
            if (receiver == null || receiver == current) {
                msg("Invalid Receiver!"); return;
            }
        }

        String s = input("Enter Amount:");
        if (s == null) return;
        try {
            double b = Double.parseDouble(s);
            if (!Double.isFinite(b) || b <= 0) { msg("Invalid Amount!"); return; }
            if (type != 1 && b > current.balance) { msg("Insufficient Balance!"); return; }

            if (type == 1) {
                current.balance += b;
                current.history.add("Deposited " + money(b));
            } else {
                current.balance -= b;
                current.history.add((type == 2 ? "Withdrawn " : "Transferred ") + money(b));
                if (receiver != null) {
                    receiver.balance += b;
                    receiver.history.add("Received " + money(b));
                }
            }
            save(); update(); msg("Transaction Successful!");
        } catch (NumberFormatException e) { msg("Invalid Amount!"); }
    }

    void save() {
        try (PrintWriter w = new PrintWriter(new FileWriter(file))) {
            for (Account a : accounts)
                w.println(a.name + "|" + a.number + "|" + a.pin + "|" + a.balance);
        } catch (IOException e) { msg("Save Error!"); }
    }

    void load() {
        if (!new File(file).exists()) return;
        try (BufferedReader r = new BufferedReader(new FileReader(file))) {
            String s;
            while ((s = r.readLine()) != null) {
                String[] d = s.split("\\|", -1);
                if (d.length == 4)
                    accounts.add(new Account(d[0], d[1], d[2], Double.parseDouble(d[3])));
            }
        } catch (IOException | NumberFormatException e) { msg("Load Error!"); }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BankSystem::new);
    }
}