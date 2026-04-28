// Create a “circle” class & a “point” class. 
// The coordinates of the circle are given and used within the “circle” class as object of the “point” class. 
// Display the radius and point (x,y)  of the circle along with the area of the circle.

import java.util.Scanner;

public class Main {
// Point class
class Point {
    private double x;
    private double y;

    // Constructor
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Display method
    public void displayPoint() {
        System.out.println("Center Point: (" + x + ", " + y + ")");
    }
}

// Circle class
class Circle {
    private Point center;
    private double radius;

    // Constructor
    public Circle(Point center, double radius) {
        this.center = center;
        this.radius = radius;
    }

    // Method to calculate area
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    // Display method
    public void displayCircle() {
        center.displayPoint();
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + calculateArea());
    }
}

// Main class

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input from user
        System.out.print("Enter x coordinate: ");
        double x = sc.nextDouble();

        System.out.print("Enter y coordinate: ");
        double y = sc.nextDouble();

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        // Creating objects
        Point p = new Point(x, y);
        Circle c = new Circle(p, radius);

        // Display output
        System.out.println("\nCircle Details: ");
        c.displayCircle();

        sc.close();
    }
}
