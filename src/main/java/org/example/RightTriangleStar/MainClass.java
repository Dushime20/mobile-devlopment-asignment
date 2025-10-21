package org.example.RightTriangleStar;

import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of rows for the triangle: ");
        int rows = scanner.nextInt();

        // Create object of RightTrianglePattern
        ShapePattern pattern = new RightTrianglePattern();
        pattern.display(rows);

        scanner.close();
    }

}
