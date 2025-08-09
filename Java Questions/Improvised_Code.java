/* Providing improvised versions of selected individual files (Q1.java, AbstractClass.java,
 FileHandling.java, AccessControlModifier.java, GCTest.java, Abstract.java) */
// MultipleFiles/Abstract.java (Modified)

/**
 * Defines the contract for shapes that can calculate their area.
 */
 interface Shape { // Changed to interface as it only has an abstract method

    /**
     * Calculates the area of the shape.
     *
     * @return The area of the shape.
     */
    double calculateArea();
}

/**
 * Represents a Circle, implementing the Shape interface.
 */
class Circle implements Shape {

    private final double radius; // Made private and final

    /**
     * Constructs a Circle with a given radius.
     *
     * @param radius The radius of the circle.
     */
    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() { // No parameter needed, uses instance field
        return Math.PI * Math.pow(radius, 2);
    }
}

/**
 * Represents a Square, implementing the Shape interface.
 */
class Square implements Shape {

    private final double side; // Made private and final

    /**
     * Constructs a Square with a given side length.
     *
     * @param side The length of one side of the square.
     */
    public Square(double side) {
        this.side = side;
    }

    @Override
    public double calculateArea() { // No parameter needed, uses instance field
        return Math.pow(side, 2);
    }
}

/**
 * Demonstrates polymorphism with shapes and area calculation.
 */
public class Improvised_Code {

    public static void main(String[] args) {
        // Use the interface type for polymorphism
        Shape circle = new Circle(5);
        Shape square = new Square(5);

        System.out.println("Circle area: " + circle.calculateArea());
        System.out.println("Square area: " + square.calculateArea());
    }
}
