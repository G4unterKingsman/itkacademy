package ru.gaunter.shape;

public class CircleShape {
    public final double radius;

    public CircleShape(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return Math.PI * radius *  2;
    }
}
