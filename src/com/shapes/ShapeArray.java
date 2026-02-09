package com.shapes;

public class ShapeArray {

    public static void main(String[] args) {

        Shape sphere = new Sphere(3.0);
        Shape cylinder = new Cylinder(2.0, 5.0);
        Shape cone = new Cone(2.0, 4.0);

        Shape[] shapeArray = { sphere, cylinder, cone };

        System.out.println("=== Shape Output ===\n");

        for (Shape shape : shapeArray) {
            System.out.println(shape);
            System.out.println();
        }

        // Additional test cases
        System.out.println("=== Additional Test Cases ===\n");

        Shape[] testShapes = {
                new Sphere(1.5),
                new Cylinder(1.0, 3.0),
                new Cone(4.0, 6.0)
        };

        for (Shape shape : testShapes) {
            System.out.println(shape);
            System.out.println();
        }
    }
}
