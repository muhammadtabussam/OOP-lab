import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Create the frame
            JFrame frame = new JFrame("Simple Calculator");
        frame.setSize(300, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        JTextField num1Field = new JTextField();
        JTextField num2Field = new JTextField();
        inputPanel.add(num1Field);
        inputPanel.add(num2Field);
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        // Result label
        JLabel resultLabel = new JLabel("Result:", JLabel.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        JButton addButton = new JButton("+");
        JButton subButton = new JButton("-");
        JButton mulButton = new JButton("*");
        JButton divButton = new JButton("/");

        buttonPanel.add(addButton);
        buttonPanel.add(subButton);
        buttonPanel.add(mulButton);
        buttonPanel.add(divButton);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 60, 10, 60));

        // Add Action Listeners
        ActionListener action = e -> {
            try {
                double num1 = Double.parseDouble(num1Field.getText());
                double num2 = Double.parseDouble(num2Field.getText());
                double result = 0;

                if (e.getSource() == addButton)
                    result = num1 + num2;
                else if (e.getSource() == subButton)
                    result = num1 - num2;
                else if (e.getSource() == mulButton)
                    result = num1 * num2;
                else if (e.getSource() == divButton) {
                    if (num2 == 0) {
                        resultLabel.setText("Cannot divide by zero");
                        return;
                    }
                    result = num1 / num2;
                }

                resultLabel.setText("Result: " + result);
            } catch (Exception ex) {
                resultLabel.setText("Invalid input");
            }
        };

        // Add listeners to buttons
        addButton.addActionListener(action);
        subButton.addActionListener(action);
        mulButton.addActionListener(action);
        divButton.addActionListener(action);

        // Add panels to frame
        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(resultLabel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
            // Display
            frame.setVisible(true);
        });
    }
}

