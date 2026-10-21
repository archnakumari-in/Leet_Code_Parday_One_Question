package LeetCodeDay_calculatopr;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayDeque;
import java.util.Deque;

public class Calculater extends JFrame implements ActionListener {

    private final StringBuilder expression = new StringBuilder();
    private final JTextField display;

    public Calculater() {
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 560);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 32));
        display.setBackground(new Color(245, 245, 245));
        display.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(display, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] buttons = {
                "C", "/", "%", "⌫",
                "7", "8", "9", "*",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "±", "0", ".", "="
        };

        for (String text : buttons) {
            JButton button = createButton(text);
            buttonPanel.add(button);
        }

        add(buttonPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 24));
        button.setFocusPainted(false);
        button.addActionListener(this);

        if (isOperator(text) || text.equals("=") || text.equals("C") || text.equals("⌫") || text.equals("±")) {
            button.setBackground(new Color(255, 170, 80));
            button.setForeground(Color.WHITE);
        } else if (text.equals(".") || text.equals("0") || text.equals("1") || text.equals("2") || text.equals("3")
                || text.equals("4") || text.equals("5") || text.equals("6") || text.equals("7") || text.equals("8")
                || text.equals("9") || text.equals("%")) {
            button.setBackground(new Color(80, 80, 80));
            button.setForeground(Color.WHITE);
        } else {
            button.setBackground(new Color(240, 240, 240));
            button.setForeground(Color.BLACK);
        }

        return button;
    }

    private boolean isOperator(String value) {
        return "+".equals(value) || "-".equals(value) || "*".equals(value) || "/".equals(value) || "%".equals(value);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton source = (JButton) e.getSource();
        String command = source.getText();

        switch (command) {
            case "C":
                clearAll();
                break;
            case "⌫":
                deleteLast();
                break;
            case "=":
                evaluateExpression();
                break;
            case "±":
                toggleSign();
                break;
            case ".":
                appendDecimal();
                break;
            default:
                if (isOperator(command)) {
                    insertOperator(command);
                } else {
                    appendNumber(command);
                }
                break;
        }

        updateDisplay();
    }

    private void clearAll() {
        expression.setLength(0);
        display.setText("0");
    }

    private void deleteLast() {
        if (expression.length() > 0) {
            expression.deleteCharAt(expression.length() - 1);
        }
    }

    private void appendNumber(String digit) {
        if (expression.length() == 1 && expression.charAt(0) == '0' && !".".equals(digit)) {
            expression.setLength(0);
        }

        if (expression.length() == 0) {
            expression.append(digit);
        } else {
            expression.append(digit);
        }
    }

    private void appendDecimal() {
        if (expression.length() == 0) {
            expression.append("0.");
            return;
        }

        String currentText = expression.toString();
        int lastOperatorIndex = -1;

        for (int i = currentText.length() - 1; i >= 0; i--) {
            char ch = currentText.charAt(i);
            if (isOperatorChar(ch)) {
                lastOperatorIndex = i;
                break;
            }
        }

        String currentNumber = (lastOperatorIndex == -1)
                ? currentText
                : currentText.substring(lastOperatorIndex + 1);

        if (!currentNumber.contains(".")) {
            expression.append(".");
        }
    }

    private void insertOperator(String op) {
        if (expression.length() == 0) {
            if ("-".equals(op)) {
                expression.append("-");
            }
            return;
        }

        char lastChar = expression.charAt(expression.length() - 1);

        if (isOperatorChar(lastChar)) {
            if ("-".equals(op) && lastChar != '-') {
                expression.append(op);
            } else if (!"-".equals(op)) {
                expression.setCharAt(expression.length() - 1, op.charAt(0));
            }
            return;
        }

        expression.append(op);
    }

    private void toggleSign() {
        if (expression.length() == 0) {
            expression.append("-");
            return;
        }

        String text = expression.toString();
        int lastOperatorIndex = -1;

        for (int i = text.length() - 1; i >= 0; i--) {
            if (isOperatorChar(text.charAt(i))) {
                lastOperatorIndex = i;
                break;
            }
        }

        String currentNumber = (lastOperatorIndex == -1) ? text : text.substring(lastOperatorIndex + 1);
        if (currentNumber.isEmpty()) {
            expression.append("-");
            return;
        }

        String updatedNumber;
        if (currentNumber.startsWith("-")) {
            updatedNumber = currentNumber.substring(1);
        } else {
            updatedNumber = "-" + currentNumber;
        }

        if (lastOperatorIndex == -1) {
            expression.replace(0, text.length(), updatedNumber);
        } else {
            expression.replace(lastOperatorIndex + 1, text.length(), updatedNumber);
        }
    }

    private void evaluateExpression() {
        if (expression.length() == 0) {
            return;
        }

        try {
            String result = String.valueOf(calculate(expression.toString()));
            expression.setLength(0);
            expression.append(result);
        } catch (Exception ex) {
            expression.setLength(0);
            expression.append("Error");
        }
    }

    private double calculate(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }

        String sanitized = input.trim();
        if (sanitized.equals("-")) {
            return 0;
        }

        if (sanitized.endsWith("+") || sanitized.endsWith("-") || sanitized.endsWith("*") || sanitized.endsWith("/") || sanitized.endsWith("%")) {
            sanitized = sanitized.substring(0, sanitized.length() - 1);
        }

        Deque<Double> values = new ArrayDeque<>();
        Deque<Character> operators = new ArrayDeque<>();

        StringBuilder numberBuffer = new StringBuilder();
        for (int i = 0; i < sanitized.length(); i++) {
            char ch = sanitized.charAt(i);

            if (Character.isDigit(ch) || ch == '.') {
                numberBuffer.append(ch);
            } else if (isOperatorChar(ch)) {
                if (numberBuffer.length() > 0) {
                    values.push(Double.parseDouble(numberBuffer.toString()));
                    numberBuffer.setLength(0);
                }

                while (!operators.isEmpty() && hasHigherOrEqualPrecedence(operators.peek(), ch)) {
                    applyOperator(values, operators);
                }
                operators.push(ch);
            } else {
                throw new IllegalArgumentException("Invalid expression");
            }
        }

        if (numberBuffer.length() > 0) {
            values.push(Double.parseDouble(numberBuffer.toString()));
        }

        while (!operators.isEmpty()) {
            applyOperator(values, operators);
        }

        if (values.isEmpty()) {
            return 0;
        }

        return values.pop();
    }

    private boolean isOperatorChar(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '%';
    }

    private boolean hasHigherOrEqualPrecedence(char op1, char op2) {
        int p1 = precedence(op1);
        int p2 = precedence(op2);
        return p1 >= p2;
    }

    private int precedence(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
            case '%':
                return 2;
            default:
                return -1;
        }
    }

    private void applyOperator(Deque<Double> values, Deque<Character> operators) {
        char op = operators.pop();
        double b = values.pop();
        double a = values.pop();

        switch (op) {
            case '+':
                values.push(a + b);
                break;
            case '-':
                values.push(a - b);
                break;
            case '*':
                values.push(a * b);
                break;
            case '/':
                if (b == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                values.push(a / b);
                break;
            case '%':
                if (b == 0) {
                    throw new ArithmeticException("Modulo by zero");
                }
                values.push(a % b);
                break;
            default:
                throw new IllegalArgumentException("Unsupported operator: " + op);
        }
    }

    private void updateDisplay() {
        if (expression.length() == 0) {
            display.setText("0");
        } else {
            display.setText(expression.toString());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculater());
    }
}