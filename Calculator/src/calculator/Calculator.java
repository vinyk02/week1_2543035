
package calculator;

import java.awt.*;
import java.awt.event.*;

class DivideByZeroException extends Exception {
    public DivideByZeroException(String message) {
        super(message);
    }
}

public class Calculator extends Frame implements ActionListener {

    TextField display;
    double num1 = 0, num2 = 0;
    String operator = "";

    public Calculator() {
        setLayout(new BorderLayout());

        display = new TextField();
        display.setFont(new Font("Arial", Font.BOLD, 30));
        display.setPreferredSize(new Dimension(0, 80));  
        add(display, BorderLayout.NORTH);

        Panel panel = new Panel();
        panel.setLayout(new GridLayout(5, 4));


        String buttons[] = {
            "7","8","9","/",
            "4","5","6","*",
            "1","2","3","-",
            "0","C","=","+","DEL"
        };

        for (String text : buttons) {
            Button b = new Button(text);
            b.addActionListener(this);
            panel.add(b);
        }

        add(panel, BorderLayout.CENTER);

        setTitle("Calculator");
        setBounds(500,200,500, 600);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String input = e.getActionCommand();

        try {
            if (input.matches("[0-9]")) {
                display.setText(display.getText() + input);
            }
            else if (input.matches("[+\\-*/]")) {
                num1 = Double.parseDouble(display.getText());
                operator = input;
                display.setText("");
            }
            else if (input.equals("=")) {
                num2 = Double.parseDouble(display.getText());
                double result = calculate(num1, num2, operator);
                display.setText(String.valueOf(result));
            }
            else if (input.equals("C")) {
                display.setText("");
                num1 = num2 = 0;
                operator = "";
            }
            else if (input.equals("DEL")) {
            String text = display.getText();
            if (!text.isEmpty()) {
             display.setText(text.substring(0, text.length() - 1));
    }
}

        }
        catch (DivideByZeroException ex) {
            display.setText("Error: " + ex.getMessage());
        }
        catch (Exception ex) {
            display.setText("Invalid Input");
        }
    }

    private double calculate(double a, double b, String op) throws DivideByZeroException {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/":
                if (b == 0)
                    throw new DivideByZeroException("Cannot divide by zero");
                return a / b;
        }
        return 0;
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
