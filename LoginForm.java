import java.awt.*;
import java.awt.event.*;

public class LoginForm {
    public static void main(String[] args) {

        Frame frame = new Frame("Login Form");
        frame.setLayout(new FlowLayout());

        Label userLabel = new Label("Username:");
        TextField username = new TextField(15);

        Label passLabel = new Label("Password:");
        TextField password = new TextField(15);
        password.setEchoChar('*');

        Button login = new Button("Login");
        Label message = new Label("Enter login details");

        ActionListener validate = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String user = username.getText();
                String pass = password.getText();

                if (user.equals("admin") && pass.equals("1234")) {
                    message.setText("Login Successful!");
                } else {
                    message.setText("Invalid Username or Password");
                }
            }
        };

        login.addActionListener(validate);
        username.addActionListener(validate);
        password.addActionListener(validate);

        frame.add(userLabel);
        frame.add(username);
        frame.add(passLabel);
        frame.add(password);
        frame.add(login);
        frame.add(message);

        frame.setSize(350, 200);

        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });

        frame.setVisible(true);
    }
}
