import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class StandaredCalculator extends JFrame implements ActionListener {

    private JTextField display;
    private String operator;
    private double num1, num2, result;
    private boolean startNewNumber;

    public StandaredCalculator() {

        setTitle("Standard Calculator");
        setSize(350, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        // Text field
        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        add(display, BorderLayout.NORTH);

        // Buttons panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 5, 5));

        String[] buttons = {
            "C", "Del", "/", "*",
            "7", "8", "9", "-",
            "4", "5", "6", "+",
            "1", "2", "3", "=",
            "0", ".", "+/-", "%"
        };

        for (String text : buttons) {

            JButton button = new JButton(text);

            button.setFont(new Font("Arial", Font.BOLD, 20));

            button.addActionListener(this);

            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);

        operator = "";
        num1 = num2 = result = 0;
        startNewNumber = true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String command = e.getActionCommand();

        if (command.matches("[0-9]")) {

            if (startNewNumber) {
                display.setText(command);
                startNewNumber = false;
            } else {
                display.setText(display.getText() + command);
            }

        } else if (command.equals(".")) {

            if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
                startNewNumber = false;
            }

        } else if (command.equals("C")) {

            display.setText("0");
            operator = "";
            num1 = num2 = result = 0;
            startNewNumber = true;

        } else if (command.equals("Del")) {

            String text = display.getText();

            if (text.length() > 1)
                display.setText(text.substring(0, text.length() - 1));
            else
                display.setText("0");

        } else if (command.equals("+/-")) {

            double value = Double.parseDouble(display.getText());

            value = -value;

            display.setText(String.valueOf(value));

        } else if (command.equals("%")) {

            double value = Double.parseDouble(display.getText());

            value = value / 100;

            display.setText(String.valueOf(value));

        } else if (command.equals("=")) {

            num2 = Double.parseDouble(display.getText());

            switch (operator) {

                case "+":
                    result = num1 + num2;
                    break;

                case "-":
                    result = num1 - num2;
                    break;

                case "*":
                    result = num1 * num2;
                    break;

                case "/":
                    if (num2 != 0)
                        result = num1 / num2;
                    else {
                        display.setText("Error");
                        return;
                    }
                    break;

                default:
                    return;
            }

            display.setText(String.valueOf(result));
            operator = "";
            startNewNumber = true;

        } else {

            num1 = Double.parseDouble(display.getText());
            operator = command;
            startNewNumber = true;
        }
    }

    public static void main(String[] args) {
        new StandaredCalculator();
    }
}