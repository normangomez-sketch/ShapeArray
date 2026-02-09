package com.shapes;

public class Cone extends Shape {

    private double radius;
    private double height;

    public Cone(double radius, double height) {
        if (radius < 0 || height < 0) {
            throw new IllegalArgumentException("Radius and height must be non-negative.");
        }
        this.radius = radius;
        this.height = height;
    }

    private double slantHeight() {
        return Math.sqrt((radius * radius) + (height * height));
    }

    @Override
    public double surface_area() {
        return Math.PI * radius * (radius + slantHeight());
    }

    @Override
    public double volume() {
        return (1.0 / 3.0) * Math.PI * radius * radius * height;
    }

    @Override
    public String toString() {
        return String.format(
                "Cone%nRadius: %.2f%nHeight: %.2f%nSurface Area: %.4f%nVolume: %.4f",
                radius, height, surface_area(), volume()
        );
    }
}
