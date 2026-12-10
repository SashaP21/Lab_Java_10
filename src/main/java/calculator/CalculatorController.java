package calculator;

import java.math.BigDecimal;
import java.math.RoundingMode;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class CalculatorController {

    @FXML
    private Label display;

    private double accumulator = 0;
    private char operation = 0;
    private String current = "";
    private boolean typing = false;

    @FXML
    private void onDigit(ActionEvent event) {
        enterDigit(((Button) event.getSource()).getText());
    }

    @FXML
    private void onOperation(ActionEvent event) {
        enterOperation(((Button) event.getSource()).getText());
    }

    @FXML
    private void onKeyTyped(KeyEvent event) {
        String key = event.getCharacter();
        if (key.matches("[0-9.]")) {
            enterDigit(key);
        } else if (key.matches("[+\\-*/]")) {
            enterOperation(key);
        } else if (key.equals("=") || key.equals("\r") || key.equals("\n")) {
            enterEquals();
        }
    }

    @FXML
    private void onKeyPressed(KeyEvent event) {
        if (event.getCode() == KeyCode.ESCAPE) {
            clearAll();
        }
    }

    private void enterDigit(String digit) {
        if (!typing) {
            current = "";
            typing = true;
        }
        if (digit.equals(".")) {
            if (current.isEmpty() || current.equals("-")) {
                current += "0.";
            } else if (!current.contains(".")) {
                current += ".";
            } else {
                return;
            }
        } else {
            if (current.equals("0")) {
                current = "";
            } else if (current.equals("-0")) {
                current = "-";
            }
            current += digit;
        }
        display.setText(current);
    }

    private void enterOperation(String op) {
        if (op.equals("-") && !typing && operation != 0) {
            current = "-";
            typing = true;
            display.setText(current);
            return;
        }
        if (typing) {
            if (operation != 0) {
                double right = current.equals("-") ? 0 : Double.parseDouble(current);
                if (operation == '/' && right == 0) {
                    showDivisionByZeroError();
                    return;
                }
                accumulator = calculate(accumulator, operation, right);
                display.setText(format(accumulator));
            } else {
                accumulator = Double.parseDouble(current);
            }
            typing = false;
        }
        operation = op.charAt(0);
    }

    @FXML
    private void enterEquals() {
        if (operation == 0) {
            return;
        }
        double right = typing && !current.equals("-") ? Double.parseDouble(current) : accumulator;
        if (operation == '/' && right == 0) {
            showDivisionByZeroError();
            return;
        }
        double result = calculate(accumulator, operation, right);
        accumulator = result;
        display.setText(format(result));
        operation = 0;
        typing = false;
    }

    @FXML
    private void toggleSign() {
        if (!typing || current.isEmpty() || current.equals("-")) {
            return;
        }
        if (current.startsWith("-")) {
            current = current.substring(1);
        } else {
            current = "-" + current;
        }
        display.setText(current);
    }

    @FXML
    private void clearAll() {
        accumulator = 0;
        operation = 0;
        current = "";
        typing = false;
        display.setText("0");
    }

    private double calculate(double a, char op, double b) {
        return switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            default -> a / b;
        };
    }

    private String format(double value) {
        if (!Double.isFinite(value)) {
            return String.valueOf(value);
        }
        return BigDecimal.valueOf(value)
                .setScale(10, RoundingMode.HALF_UP)
                .stripTrailingZeros()
                .toPlainString();
    }

    private void showDivisionByZeroError() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setHeaderText("Деление на ноль");
        alert.setContentText("На ноль делить нельзя. Введите новое выражение.");
        alert.showAndWait();
        clearAll();
    }
}
