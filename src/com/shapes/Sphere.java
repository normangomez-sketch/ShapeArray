package com.shapes;

public class Sphere extends Shape {

    private double radius;

    public Sphere(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Radius must be non-negative.");
        }
        this.radius = radius;
    }

    @Override
    public double surface_area() {
        return 4.0 * Math.PI * radius * radius;
    }

    @Override
    public double volume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }

    @Override
    public String toString() {
        return String.format(
                "Sphere%nRadius: %.2f%nSurface Area: %.4f%nVolume: %.4f",
                radius, surface_area(), volume()
        );
    }
}