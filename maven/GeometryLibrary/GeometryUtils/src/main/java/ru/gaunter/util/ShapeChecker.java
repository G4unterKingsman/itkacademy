package ru.gaunter.util;

import ru.gaunter.shape.CircleShape;
import ru.gaunter.shape.RectangleShape;
import ru.gaunter.shape.TriangleShape;

public class ShapeChecker {

    public static boolean isValidShape(CircleShape circleShape){
       return true;
    }

    public static boolean isValidShape(RectangleShape rectangleShape){
        return true;
    }
    public static boolean isValidShape(TriangleShape circleShape){
        double x = circleShape.x;
        double y = circleShape.y;
        double z = circleShape.z;

        return x > 0 && y > 0 && z > 0 &&
               x + y > z &&
               x + z > y &&
               y + z > x;
    }
}
