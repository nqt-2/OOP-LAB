package hust.soict.it2.lab01;
import java.util.Arrays;
import java.util.Scanner;

public class Array {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        double[] myArray = new double[n];
        double sum = 0;

        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            myArray[i] = scanner.nextDouble();
            sum += myArray[i];
        }

        System.out.println("Original array: " + Arrays.toString(myArray));

        Arrays.sort(myArray);
        System.out.println("Sorted array: " + Arrays.toString(myArray));

        double average = (n > 0) ? (sum / n) : 0;
        System.out.println("Sum of array elements: " + sum);
        System.out.println("Average value of array elements: " + average);

        scanner.close();
    }
}