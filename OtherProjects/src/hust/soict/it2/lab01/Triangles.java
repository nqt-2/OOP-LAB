package hust.soict.it2.lab01;

import java.util.Scanner;

public class Triangles {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the height of the triangle (n): ");
        int n = scanner.nextInt();
        
        for (int i = 1; i <= n; i++) {
            // In khoảng trắng bên trái để căn giữa tam giác
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // In các dấu sao (*) trên mỗi dòng (số lượng dấu sao là 2*i - 1)
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            // Xuống dòng sau khi hoàn thành một hàng
            System.out.println();
        }
        
        scanner.close();
    }
}