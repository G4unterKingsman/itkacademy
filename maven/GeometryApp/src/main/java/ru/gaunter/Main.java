package ru.gaunter;

import ru.gaunter.shape.CircleShape;
import ru.gaunter.shape.RectangleShape;
import ru.gaunter.shape.TriangleShape;
import ru.gaunter.tpshapes.Cube;
import ru.gaunter.tpshapes.Cylinder;
import ru.gaunter.tpshapes.Sphere;
import ru.gaunter.util.ShapeChecker;

public class Main {
    public static void main(String[] args) {
        CircleShape circleShape = new CircleShape(3);
        TriangleShape triangleShape = new TriangleShape(1,4,123);
        RectangleShape rectangleShape = new RectangleShape(4,5);
        System.out.println("Треугольник - Площадь: " + triangleShape.getArea() + " Периметр: " +  triangleShape.getPerimeter());
        System.out.println("Круг - Площадь: " + circleShape.getArea()+ " Периметр: " +  circleShape.getPerimeter());
        System.out.println("Прямоугольник - Площадь: " + rectangleShape.getArea()+ " Периметр: " +  rectangleShape.getPerimeter());

        System.out.println(ShapeChecker.isValidShape(circleShape));
        System.out.println(ShapeChecker.isValidShape(triangleShape));
        System.out.println(ShapeChecker.isValidShape(rectangleShape));


        Cube cube = new Cube(4);
        Sphere sphere = new Sphere(5);
        Cylinder cylinder = new Cylinder(4,3);


        System.out.println("Куб - Площадь поверхности: " + cube.getSurfaceArea() + " Обьём: " +  cube.getVolume());
        System.out.println("Сфера - Площадь поверхности: " + sphere.getSurfaceArea() + " Обьём: " +  sphere.getVolume());
        System.out.println("Целиндр - Площадь поверхности: " + cylinder.getSurfaceArea() + " Обьём: " +  cylinder.getVolume());
    }
}