package ru.gaunter.shape;

public class RectangleShape {
    public final double width;
    public final double height;

    public RectangleShape(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return 2 * width +  2 * height;
    }
}
