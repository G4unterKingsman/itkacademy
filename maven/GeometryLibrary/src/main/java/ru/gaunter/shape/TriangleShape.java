package ru.gaunter.shape;

public class TriangleShape {
    public final double x;
    public final double y;
    public final double z;

    public TriangleShape(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public double getArea() {
        double s = (y+z+x) / 2;
        return Math.sqrt(s * (s - x) * (s - y) * (s - z));
    }

    public double getPerimeter() {
        return y+z+x;
    }

}
