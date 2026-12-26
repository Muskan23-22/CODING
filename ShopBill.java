import java.awt.*;
import java.awt.event.*;

public class ShopBill extends Frame implements ActionListener {
    TextField item = new TextField(), price = new TextField(),
              qty = new TextField();
    TextArea bill = new TextArea();
    double total = 0;

    ShopBill() {
        setTitle("Shopping Billing System");
        setSize(500, 500);
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(235, 243, 255));

        Label title = new Label("SHOPPING BILLING SYSTEM", Label.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.BLUE);
        add(title, BorderLayout.NORTH);

        Panel p = new Panel(new GridLayout(3, 2, 8, 8));
        p.add(new Label("Product Name:")); p.add(item);
        p.add(new Label("Price:")); p.add(price);
        p.add(new Label("Quantity:")); p.add(qty);

        Panel center = new Panel(new BorderLayout(8, 8));
        center.add(p, BorderLayout.NORTH);
        bill.setEditable(false);
        center.add(bill, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        Panel buttons = new Panel();
        for (String s : new String[]{"Add Item", "Total Bill", "New Bill", "Exit"}) {
            Button b = new Button(s);
            b.addActionListener(this);
            buttons.add(b);
        }
        add(buttons, BorderLayout.SOUTH);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { dispose(); }
        });
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "Add Item":
                try {
                    double p = Double.parseDouble(price.getText());
                    int q = Integer.parseInt(qty.getText());
                    if (item.getText().trim().isEmpty() ||
                        !Double.isFinite(p) || p <= 0 || q <= 0)
                        throw new NumberFormatException();

                    total += p * q;
                    bill.append(item.getText() + " x " + q +
                                " = Rs. " + (p * q) + "\n");
                    item.setText(""); price.setText(""); qty.setText("");
                } catch (NumberFormatException ex) {
                    bill.append("Invalid input!\n");
                }
                break;

            case "Total Bill":
                bill.append("\nTotal = Rs. " + total + "\n");
                break;

            case "New Bill":
                total = 0;
                bill.setText("");
                item.setText(""); price.setText(""); qty.setText("");
                break;

            case "Exit":
                dispose();
        }
    }

    public static void main(String[] args) {
        new ShopBill();
    }
}