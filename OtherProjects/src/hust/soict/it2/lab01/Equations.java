package hust.soict.it2.lab01;

import javax.swing.JOptionPane;

public class Equations {
    public static void main(String[] args) {
        Object[] options = {
            "Linear Equation",
            "System of 2 Linear Equations",
            "Second-degree Equation"
        };

        int choice = JOptionPane.showOptionDialog(
            null,
            "Enter the type of equation:",
            "Equation Options",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]
        );

        switch (choice) {
            case 0:
                String strNum1 = JOptionPane.showInputDialog(
                    null, "Input a (ax + b = 0):",
                    "Input a", JOptionPane.INFORMATION_MESSAGE
                );
                String strNum2 = JOptionPane.showInputDialog(
                    null, "Input b (ax + b = 0):",
                    "Input b", JOptionPane.INFORMATION_MESSAGE
                );

                if (strNum1 == null || strNum2 == null) {
                    break;
                }

                double num1 = Double.parseDouble(strNum1);
                double num2 = Double.parseDouble(strNum2);
                double answer = solveLinear(num1, num2);

                JOptionPane.showMessageDialog(
                    null,
                    "The result is: " + answer,
                    "Answer",
                    JOptionPane.INFORMATION_MESSAGE
                );
                break;

            case 1:
                String[][] strNum = new String[2][3];
                double[][] nums = new double[2][3];

                for (int i = 0; i < 2; i++) {
                    for (int j = 0; j < 3; j++) {
                        strNum[i][j] = JOptionPane.showInputDialog(
                            null,
                            "Input coefficient or constant:",
                            "Input arguments",
                            JOptionPane.INFORMATION_MESSAGE
                        );

                        if (strNum[i][j] == null) {
                            return;
                        }

                        nums[i][j] = Double.parseDouble(strNum[i][j]);
                    }
                }

                double[] answerSystem = solveSysLinear(
                    nums[0][0], nums[0][1],
                    nums[1][0], nums[1][1],
                    nums[0][2], nums[1][2]
                );

                if (answerSystem != null) {
                    JOptionPane.showMessageDialog(
                        null,
                        "The result is: x = " + answerSystem[0]
                            + ", y = " + answerSystem[1],
                        "Answer",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                }
                break;

            case 2:
                String strA = JOptionPane.showInputDialog("Input a:");
                String strB = JOptionPane.showInputDialog("Input b:");
                String strC = JOptionPane.showInputDialog("Input c:");

                if (strA == null || strB == null || strC == null) {
                    break;
                }

                double[] roots = solveSecond(
                    Double.parseDouble(strA),
                    Double.parseDouble(strB),
                    Double.parseDouble(strC)
                );

                if (roots != null) {
                    String result = "The result is: ";
                    for (int i = 0; i < roots.length; i++) {
                        result += "x" + (i + 1) + " = " + roots[i];
                        if (i < roots.length - 1) {
                            result += ", ";
                        }
                    }

                    JOptionPane.showMessageDialog(
                        null, result, "Answer", JOptionPane.INFORMATION_MESSAGE
                    );
                }
                break;

            default:
                break;
        }
    }

    static double solveLinear(double a, double b) {
        if (a == 0) {
            JOptionPane.showMessageDialog(
                null, "a cannot be 0", "Error", JOptionPane.ERROR_MESSAGE
            );
            System.exit(0);
        }
        return -b / a;
    }

    static double[] solveSysLinear(
        double a11, double a12,
        double a21, double a22,
        double b1, double b2
    ) {
        double determinant = a11 * a22 - a21 * a12;
        double determinantX = b1 * a22 - b2 * a12;
        double determinantY = a11 * b2 - a21 * b1;

        if (determinant == 0 && determinantX == 0 && determinantY == 0) {
            JOptionPane.showMessageDialog(
                null,
                "The system has infinitely many solutions",
                "Infinite Solutions",
                JOptionPane.INFORMATION_MESSAGE
            );
            return null;
        }

        if (determinant == 0) {
            JOptionPane.showMessageDialog(
                null,
                "The system has no solution",
                "No Solution",
                JOptionPane.INFORMATION_MESSAGE
            );
            return null;
        }

        return new double[] {
            determinantX / determinant,
            determinantY / determinant
        };
    }

    static double[] solveSecond(double a, double b, double c) {
        if (a == 0) {
            JOptionPane.showMessageDialog(
                null, "a cannot be 0", "Error", JOptionPane.ERROR_MESSAGE
            );
            return null;
        }

        double delta = b * b - 4 * a * c;

        if (delta == 0) {
            return new double[] { -b / (2 * a) };
        }

        if (delta < 0) {
            JOptionPane.showMessageDialog(
                null, "The equation has no real roots",
                "No real roots",
                JOptionPane.INFORMATION_MESSAGE
            );
            return null;
        }

        double squareRoot = Math.sqrt(delta);
        return new double[] {
            (-b + squareRoot) / (2 * a),
            (-b - squareRoot) / (2 * a)
        };
    }
}
