package com.shapes;

public class Cylinder extends Shape {

    private double radius;
    private double height;

    public Cylinder(double radius, double height) {
        if (radius < 0 || height < 0) {
            throw new IllegalArgumentException("Radius and height must be non-negative.");
        }
        this.radius = radius;
        this.height = height;
    }

    @Override
    public double surface_area() {
        return 2.0 * Math.PI * radius * (radius + height);
    }

    @Override
    public double volume() {
        return Math.PI * radius * radius * height;
    }

    @Override
    public String toString() {
        return String.format(
                "Cylinder%nRadius: %.2f%nHeight: %.2f%nSurface Area: %.4f%nVolume: %.4f",
                radius, height, surface_area(), volume()
        );
    }
}
