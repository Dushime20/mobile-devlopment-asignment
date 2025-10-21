package org.example.RightTriangleStar;

// Concrete class that extends ShapePattern
public class RightTrianglePattern extends ShapePattern {

    // Implement abstract method
    @Override
    public void display(int rows) {
        System.out.println("Right Triangle Star Pattern:\n");

        // Print right triangle star pattern
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
