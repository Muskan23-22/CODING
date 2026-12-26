import java.awt.*;
import java.awt.event.*;

public class ShoppingSystem extends Frame implements ActionListener {

    CardLayout cards = new CardLayout();
    Panel main = new Panel(cards);

    Color blue = new Color(25, 75, 145);
    Color light = new Color(235, 243, 255);

    TextField name = new TextField(20);
    TextField price = new TextField(20);
    TextField qty = new TextField(20);

    TextArea receipt = new TextArea();
    double total = 0;
    String bill = "";

    ShoppingSystem() {
        setTitle("Shopping Billing System");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        home();
        dashboard();
        product();
        viewBill();

        add(main);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        cards.show(main, "home");
        setVisible(true);
    }

    Panel page(String id, String title) {
        Panel p = new Panel(new BorderLayout(15, 15));
        p.setBackground(light);

        Label l = new Label(title, Label.CENTER);
        l.setFont(new Font("Arial", Font.BOLD, 28));
        l.setForeground(blue);

        p.add(l, BorderLayout.NORTH);
        main.add(p, id);
        return p;
    }

    Button button(String text) {
        Button b = new Button(text);
        b.setFont(new Font("Arial", Font.BOLD, 16));
        b.setBackground(blue);
        b.setForeground(Color.WHITE);
        b.addActionListener(this);
        return b;
    }

    void home() {
        Panel p = page("home", "ABC SHOP");
        Panel menu = new Panel(new GridLayout(3, 1, 15, 15));
        menu.setBackground(light);

        menu.add(new Label("SHOPPING BILLING SYSTEM", Label.CENTER));
        menu.add(button("START BILLING"));
        menu.add(button("EXIT"));

        p.add(menu, BorderLayout.CENTER);
    }

    void dashboard() {
        Panel p = page("menu", "SHOPPING DASHBOARD");
        Panel menu = new Panel(new GridLayout(3, 2, 15, 15));
        menu.setBackground(light);

        String[] options = {
            "ADD PRODUCT", "GENERATE BILL",
            "VIEW BILL", "NEW BILL", "HOME", "EXIT"
        };

        for (String s : options)
            menu.add(button(s));

        p.add(menu, BorderLayout.CENTER);
    }

    void product() {
        Panel p = page("product", "ADD PRODUCT");
        Panel form = new Panel(new GridLayout(4, 2, 15, 15));
        form.setBackground(light);

        form.add(new Label("Product Name:")); form.add(name);
        form.add(new Label("Price:")); form.add(price);
        form.add(new Label("Quantity:")); form.add(qty);
        form.add(button("ADD")); form.add(button("BACK"));

        p.add(form, BorderLayout.CENTER);
    }

    void viewBill() {
        Panel p = page("bill", "SHOPPING BILL");
        receipt.setEditable(false);
        receipt.setFont(new Font("Monospaced", Font.PLAIN, 16));

        p.add(receipt, BorderLayout.CENTER);
        p.add(button("BACK"), BorderLayout.SOUTH);
    }

    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();

        switch (s) {
            case "START BILLING":
            case "BACK":
                cards.show(main, "menu");
                break;

            case "ADD PRODUCT":
                cards.show(main, "product");
                break;

            case "ADD":
                try {
                    double p = Double.parseDouble(price.getText());
                    int q = Integer.parseInt(qty.getText());
                    String n = name.getText().trim();

                    if (n.isEmpty() || !Double.isFinite(p)
                            || p <= 0 || q <= 0)
                        throw new NumberFormatException();

                    total += p * q;
                    bill += n + " x " + q + " = Rs. "
                            + String.format("%.2f", p * q) + "\n";

                    name.setText("");
                    price.setText("");
                    qty.setText("");
                    cards.show(main, "menu");

                } catch (NumberFormatException ex) {
                    name.setText("");
                    price.setText("");
                    qty.setText("");
                }
                break;

            case "GENERATE BILL":
            case "VIEW BILL":
                receipt.setText("        ABC SHOP\n"
                    + "------------------------------\n"
                    + bill + "------------------------------\n"
                    + String.format("Total = Rs. %.2f", total));
                cards.show(main, "bill");
                break;

            case "NEW BILL":
                total = 0;
                bill = "";
                receipt.setText("");
                cards.show(main, "menu");
                break;

            case "HOME":
                cards.show(main, "home");
                break;

            case "EXIT":
                dispose();
                break;
        }
    }

    public static void main(String[] args) {
        new ShoppingSystem();
    }
}
