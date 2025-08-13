import java.awt.*;
import java.awt.event.*;

public class Calcgui extends Frame implements ActionListener {
    private final TextField textField;
    private String currentInput = "";
    private double num1, num2, result;
    private String operator = "";

    public Calcgui() {
        // Set up the frame
        setSize(300, 400);
        setTitle("Simple Calculator");
        setLayout(new BorderLayout());

        // Create text field
        textField = new TextField();
        textField.setEditable(false);
        add(textField, BorderLayout.NORTH);

        // Create panel for buttons
        Panel panel = new Panel();
        panel.setLayout(new GridLayout(4, 4, 5, 5));
        add(panel, BorderLayout.CENTER);

        // Button labels
        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+"
        };

        // Add buttons to panel
        for (String label : buttons) {
            Button button = new Button(label);
            button.addActionListener(this);
            panel.add(button);
        }

        // Close button
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (Character.isDigit(command.charAt(0)) || command.equals(".")) {
            // Number or decimal input
            if (command.equals(".") && currentInput.contains(".")) return;
            currentInput += command;
            textField.setText(currentInput);
        } else if (command.equals("=")) {
            // Calculate result
            num2 = Double.parseDouble(currentInput);
            switch (operator) {
                case "+" -> result = num1 + num2;
                case "-" -> result = num1 - num2;
                case "*" -> result = num1 * num2;
                case "/" -> result = num2 != 0 ? num1 / num2 : Double.NaN;
            }
            textField.setText(Double.isNaN(result) ? "Error" : String.valueOf(result));
            currentInput = "";
        } else {
            // Operation (+, -, *, /)
            if (!currentInput.isEmpty()) {
                num1 = Double.parseDouble(currentInput);
                currentInput = "";
            }
            operator = command;
        }
    }

    public static void main(String[] args) {
        new Calcgui();
    }
}
