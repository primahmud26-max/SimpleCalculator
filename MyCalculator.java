package mycalculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;

public class MyCalculator extends JFrame {

    JTextField display;
    JTextArea history;

    double firstNumber = 0;
    String operator = "";
    boolean newNumber = true;
    boolean darkMode = true;

    DecimalFormat df = new DecimalFormat("0.##########");

    public MyCalculator() {

        setTitle("My Java Calculator");
        setSize(420, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 30));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);

        JButton themeButton = new JButton("Dark / Light");
        themeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                darkMode = !darkMode;
                changeTheme();
            }
        });

        JPanel top = new JPanel(new BorderLayout(5, 5));
        top.add(display, BorderLayout.CENTER);
        top.add(themeButton, BorderLayout.SOUTH);

        add(top, BorderLayout.NORTH);

        history = new JTextArea();
        history.setEditable(false);
        history.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane scroll = new JScrollPane(history);
        scroll.setBorder(BorderFactory.createTitledBorder("History"));

        add(scroll, BorderLayout.EAST);

        JPanel panel = new JPanel(new GridLayout(5, 4, 5, 5));

        String buttons[] = {
            "C", "DEL", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "+/-", "0", ".", "="
        };

        for (int i = 0; i < buttons.length; i++) {

            final String value = buttons[i];

            JButton button = new JButton(value);
            button.setFont(new Font("Arial", Font.BOLD, 20));

            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    buttonClick(value);
                }
            });

            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);

        changeTheme();

        setVisible(true);
    }

    void buttonClick(String value) {

        if (value.matches("[0-9]")) {

            if (newNumber || display.getText().equals("0")) {
                display.setText(value);
                newNumber = false;
            } else {
                display.setText(display.getText() + value);
            }

        }

        else if (value.equals(".")) {

            if (newNumber) {
                display.setText("0.");
                newNumber = false;
            } else if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }

        }

        else if (value.equals("C")) {

            display.setText("0");
            firstNumber = 0;
            operator = "";
            newNumber = true;

        }

        else if (value.equals("DEL")) {

            if (!newNumber) {
                String text = display.getText();

                if (text.length() > 1) {
                    display.setText(
                        text.substring(0, text.length() - 1)
                    );
                } else {
                    display.setText("0");
                }
            }

        }

        else if (value.equals("+/-")) {

            double n = Double.parseDouble(display.getText());
            display.setText(df.format(-n));

        }

        else if (value.equals("%")) {

            double n = Double.parseDouble(display.getText());
            display.setText(df.format(n / 100));
            newNumber = true;

        }

        else if (value.equals("+") ||
                 value.equals("-") ||
                 value.equals("*") ||
                 value.equals("/")) {

            firstNumber = Double.parseDouble(display.getText());
            operator = value;
            newNumber = true;

        }

        else if (value.equals("=")) {

            if (operator.equals("")) {
                return;
            }

            double secondNumber =
                Double.parseDouble(display.getText());

            double result = 0;

            if (operator.equals("+")) {
                result = firstNumber + secondNumber;
            }

            else if (operator.equals("-")) {
                result = firstNumber - secondNumber;
            }

            else if (operator.equals("*")) {
                result = firstNumber * secondNumber;
            }

            else if (operator.equals("/")) {

                if (secondNumber == 0) {
                    JOptionPane.showMessageDialog(
                        this, "Cannot divide by zero!"
                    );
                    display.setText("0");
                    operator = "";
                    newNumber = true;
                    return;
                }

                result = firstNumber / secondNumber;
            }

            history.append(
                df.format(firstNumber) + " " +
                operator + " " +
                df.format(secondNumber) + " = " +
                df.format(result) + "\n"
            );

            display.setText(df.format(result));

            operator = "";
            newNumber = true;
        }
    }

    void changeTheme() {

        Color bg;
        Color fg;

        if (darkMode) {
            bg = Color.DARK_GRAY;
            fg = Color.WHITE;
        } else {
            bg = Color.WHITE;
            fg = Color.BLACK;
        }

        getContentPane().setBackground(bg);
        display.setBackground(bg);
        display.setForeground(fg);
        history.setBackground(bg);
        history.setForeground(fg);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MyCalculator();
            }
        });
    }
}
