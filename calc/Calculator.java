package calc;

import javax.swing. *;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame implements ActionListener {
    private JTextField display;
    private double num1, num2, result;
    private String operator;
    private boolean isNewClaculation = true;

    public Calculator() {
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        display = new JTextField();
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 20));
        display.setText("0");
        add(display, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 4, 5, 5));

        String[] buttons = {
                "C", "X", "/", "*",
                "7", "8", "9", "-",
                "4", "5", "6", "+",
                "1", "2", "3", "=",
                "0", ".", "", ""
        };

        for (int i = 0; i < 16; i++) {
            if(!buttons[i].isEmpty()){
                JButton button = new JButton(buttons[i]);
                button.setFont(new Font("Arial", Font.BOLD, 10));
                button.addActionListener(this);

                if(buttons[i].equals("=")) {
                    button.setBackground(new Color(255, 165, 0));
                }else if("+-*/".contains(buttons[i])){
                    button.setBackground(new Color(152, 151, 149));
                }else if("CX".contains(buttons[i])) {
                    button.setBackground(new Color(255, 100, 100));
                }
                buttonPanel.add(button);
            }

            add(buttonPanel, BorderLayout.CENTER);
            setVisible(true);
        }

    }

    @Override
    public void actionPerformed(ActionEvent a) {
        String command = a.getActionCommand();

        try {
            if (command.matches("[0-9]")){
                if (isNewClaculation || display.getText().equals("0")){
                    display.setText(command);
                    isNewClaculation = false;
                } else {
                    display.setText(display.getText() + command);
                }
            } else if (command.equals("C")) {
                display.setText("0");
                isNewClaculation = true;
                num1 = num2 = result = 0;
                operator = null;
            } else if (command.equals("X")) {
                String current = display.getText();
                if(current.length() > 1){
                    display.setText(current.substring(0, current.length()-1));
                } else {
                    display.setText("0");
                    isNewClaculation = true;
                }
            } else if ("+-*/".contains(command)) {
                if (!isNewClaculation && operator == null) {
                    calculate();
                }
                num1 = Double.parseDouble(display.getText());
                operator = command;
                isNewClaculation = true;
            } else if (command.equals("=")) {
                if (operator != null && !isNewClaculation) {
                    calculate();
                }
            }

        } catch (Exception e){
            display.setText("Error");
            isNewClaculation = true;
        }
    }

    private void calculate() {
        try{
            num2 = Double.parseDouble(display.getText());

            switch(operator){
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
                    if (num2 != 0){
                       result = num1 / num2;
                    } else {
                        throw new ArithmeticException("Division by zero");
                    }
                    break;



            }

            if (result == (long) result){
                display.setText(String.valueOf((long)result));
            } else {
              display.setText(String.valueOf(result));
            }

        } catch (Exception e){
            display.setText("Error" + e.getMessage());
            isNewClaculation = true;
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        new Calculator();
    }
}
