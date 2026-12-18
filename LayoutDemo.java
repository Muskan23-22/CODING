import java.awt.*;
import java.awt.event.*;

public class LayoutDemo {
    public static void main(String[] args) {
        Frame f = new Frame("Layout Demo");
        f.setLayout(new GridLayout(3, 1));

        Panel flow = new Panel(new FlowLayout());
        flow.add(new Button("One"));
        flow.add(new Button("Two"));
        flow.add(new Button("Three"));

        Panel border = new Panel(new BorderLayout());
        border.add(new Button("North"), BorderLayout.NORTH);
        border.add(new Button("South"), BorderLayout.SOUTH);
        border.add(new Button("East"), BorderLayout.EAST);
        border.add(new Button("West"), BorderLayout.WEST);
        border.add(new Button("Center"), BorderLayout.CENTER);

        Panel grid = new Panel(new GridLayout(2, 2));
        grid.add(new Button("1"));
        grid.add(new Button("2"));
        grid.add(new Button("3"));
        grid.add(new Button("4"));

        f.add(flow);
        f.add(border);
        f.add(grid);

        f.setSize(400, 450);

        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                f.dispose();
            }
        });

        f.setVisible(true);
    }
}
