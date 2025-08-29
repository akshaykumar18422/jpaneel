import javax.swing.*;
import java.awt.*;

public class jpanel {
    public static void main(String[] args) {
        // Create a frame (main window)
        JFrame frame = new JFrame("JPanel Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        // Create a JPanel
        JPanel panel = new JPanel();
        panel.setBackground(Color.CYAN); // set background color
        panel.setLayout(new FlowLayout()); // set layout

        // Add components to the panel
        JLabel label = new JLabel("Hello, this is me akshay !");
        JButton button = new JButton("Click Me");

        panel.add(label);
        panel.add(button);

        // Add the panel to the frame
        frame.add(panel, BorderLayout.CENTER);

        // Make frame visible
        frame.setVisible(true);
    }
}
