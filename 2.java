// AWT Event Handling Example
// Name: Ananya Bisht

import java.awt.*;
import java.awt.event.*;

public class Main extends Frame implements ActionListener {
    TextField tf;
    Button b;
    Label messageLabel;

    Main() {
        setLayout(new FlowLayout());

        Label l = new Label("Enter your name:");
        tf = new TextField(20);
        b = new Button("Click Me");
        messageLabel = new Label("");

        add(l);
        add(tf);
        add(b);
        add(messageLabel);

        // Register the button with the ActionListener
        b.addActionListener(this);

        setTitle("AWT Example - Ananya Bisht");
        setSize(300, 200);
        setVisible(true);

        // Allow closing the window properly
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    // This method runs when button is clicked
    public void actionPerformed(ActionEvent e) {
        String name = tf.getText();
        messageLabel.setText("Hello, " + name + "!");
        System.out.println("Hello, " + name + "!");
    }

    public static void main(String[] args) {
        new Main();
    }
}
