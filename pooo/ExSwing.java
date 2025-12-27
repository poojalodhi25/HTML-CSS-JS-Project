import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ExSwing {
    public static void main(String[] args) {
        // Create a JFrame
        JFrame f = new JFrame("Swing Example");

        // Labels and text fields
        JLabel l1 = new JLabel("Enter your name:");
        JLabel l2 = new JLabel("Enter your age:");
        JLabel l3 = new JLabel("Select gender:");

        JTextField tf1 = new JTextField();
        JTextField tf2 = new JTextField();

        // Buttons
        JButton b1 = new JButton("Click me");
        JButton b2 = new JButton("Cancel");

        // Radio Buttons
        ButtonGroup genderGroup = new ButtonGroup();
        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");

        // ComboBox
        String[] countries = {"India", "Australia", "USA"};
        JComboBox<String> cb = new JComboBox<>(countries);

        // Set Layout for JFrame
        f.setLayout(null);

        // Set bounds for components (adjusted for better positioning)
        l1.setBounds(50, 30, 120, 20);
        tf1.setBounds(170, 30, 150, 20);

        l2.setBounds(50, 70, 120, 20);
        tf2.setBounds(170, 70, 150, 20);

        l3.setBounds(50, 110, 120, 20);
        male.setBounds(170, 110, 60, 20);
        female.setBounds(240, 110, 80, 20);

        cb.setBounds(170, 150, 150, 20);

        b1.setBounds(50, 200, 100, 30);
        b2.setBounds(170, 200, 100, 30);

        // Add radio buttons to button group
        genderGroup.add(male);
        genderGroup.add(female);

        // Add components to the frame
        f.add(l1);
        f.add(tf1);
        f.add(l2);
        f.add(tf2);
        f.add(l3);
        f.add(male);
        f.add(female);
        f.add(cb);
        f.add(b1);
        f.add(b2);

        // Frame settings
        f.setSize(400, 300);
        f.setLocation(200, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // Exit the application when the window is closed
        f.setVisible(true);
    }
}
