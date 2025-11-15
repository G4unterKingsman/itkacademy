package ru.gaunter.tpshapes;

public class Cylinder {
    public final double radius;
    public final double height;

    public Cylinder(double radius, double height) {

        this.radius = radius;
        this.height = height;
    }

    public double getVolume() {
        return Math.PI * Math.pow(radius, 2) * height;
    }

    public double getSurfaceArea() {
        return 2 * Math.PI * radius * (radius + height);
    }

}
