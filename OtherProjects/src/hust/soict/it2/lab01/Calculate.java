package hust.soict.it2.lab01;

import java.util.Objects;
import javax.swing.JOptionPane;

public class Calculate {
    public static void main(String[] args) {
        String strNum1, strNum2, strOpe;
        String strNoti = "The result is: ";
        double num1, num2;

        strNum1 = JOptionPane.showInputDialog(null, "Input the first number: ", "Input the first number", JOptionPane.INFORMATION_MESSAGE);
        strNum2 = JOptionPane.showInputDialog(null, "Input the second number: ", "Input the second number", JOptionPane.INFORMATION_MESSAGE);
        num1 = Double.parseDouble(strNum1);
        num2 = Double.parseDouble(strNum2);
        strOpe = JOptionPane.showInputDialog(null, "Input the operation(+, -, *, /): ", "Input the operation", JOptionPane.INFORMATION_MESSAGE);

        if (Objects.equals(strOpe, "+")) {
            double answer = add(num1, num2);
            strNoti += Double.toString(answer);
            JOptionPane.showMessageDialog(null, strNoti, "Answer", JOptionPane.INFORMATION_MESSAGE);
        } else if (Objects.equals(strOpe, "-")) {
            double answer = sub(num1, num2);
            strNoti += Double.toString(answer);
            JOptionPane.showMessageDialog(null, strNoti, "Answer", JOptionPane.INFORMATION_MESSAGE);
        } else if (Objects.equals(strOpe, "*")) {
            double answer = mul(num1, num2);
            strNoti += Double.toString(answer);
            JOptionPane.showMessageDialog(null, strNoti, "Answer", JOptionPane.INFORMATION_MESSAGE);
        } else if (Objects.equals(strOpe, "/")) {
            double answer = div(num1, num2);
            strNoti += Double.toString(answer);
            JOptionPane.showMessageDialog(null, strNoti, "Answer", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Invalid Operator", "Operator error", JOptionPane.ERROR_MESSAGE);
        }
        System.exit(0);
    }

    static double mul(double a, double b) {
        return a * b;
    }

    static double add(double a, double b) {
        return a + b;
    }

    static double sub(double a, double b) {
        return a - b;
    }

    static double div(double a, double b) {
        if (b == 0) {
            JOptionPane.showMessageDialog(null, "The divisor cannot be 0", "Divisor Error", JOptionPane.ERROR_MESSAGE);
            System.exit(0);
        }
        return a / b;
    }
}
