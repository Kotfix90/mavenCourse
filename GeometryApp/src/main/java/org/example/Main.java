package org.example;

import libs.geometry.Circle;
import libs.geometry.Rectangle;
import libs.geometry.Triangle;
import libs.geometry.RightTriangle;
import utils.geometry.ShapeComparator;

import libs.geometry.Cube;
import libs.geometry.Sphere;

public class Main {
    public static void main(String[] args) {

        try {
            Triangle triangle = new Triangle(4.4f, 7.1f, 3.0f);
                    System.out.print("Периметр треугольника: " + triangle.getPerimeter()
                    + "\nПлощадь треугольника по формуле Герона " + triangle.getArea()+"\n");
        }
        catch(IllegalArgumentException e){
            System.out.println("Невозможно создать треугольник "+e.getMessage());
        }

        RightTriangle rightTriangle = new RightTriangle(3.5f, 4.1f);
        System.out.println("Периметр прямоугольного треугольника: " + rightTriangle.getPerimeter()
                + "\nПлощадь прямоугольного треугольника " + rightTriangle.getArea());

        Rectangle rectangle = new Rectangle(4f, 7f);
        System.out.println("Периметр прямоугольника: " + rectangle.getPerimeter()
                + "\nПлощадь прямоугольника " + rectangle.getArea());

        Circle circle = new Circle(20f);
        System.out.println("Длина окружности: " + circle.getCircleLength()
                + "\nПлощадь круга: " + circle.getArea());

        ShapeComparator comparator = new ShapeComparator();
        comparator.printComparison(rectangle, circle);

        System.out.println("-------Трехмерные фигуры-------");

        Sphere sphere = new Sphere(4f);
        System.out.println("Площадь поверхности сферы: "+sphere.getSurfaceArea());
        System.out.println("Объем сферы: "+sphere.getVolume());

        Cube cube = new Cube(3.6f);
        System.out.println("Площадь поверхности куба: "+cube.getSurfaceArea());
        System.out.println("Объем куба: "+cube.getVolume());

        comparator.printComparison(cube, sphere);

    }
}
