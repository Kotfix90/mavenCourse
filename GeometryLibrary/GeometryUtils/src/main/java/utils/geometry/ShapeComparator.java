package utils.geometry;

import libs.geometry.IShape;
import libs.geometry.IShape3D;

public class ShapeComparator {

    private int compare2D(IShape shape1, IShape shape2) {
        return Float.compare(shape1.getArea(), shape2.getArea());
    }

    private int compare3D(IShape3D shape3d1, IShape3D shape3d2) {
        return Float.compare(shape3d1.getVolume(), shape3d2.getVolume());
    }

    public void printComparison(IShape shape1, IShape shape2) {
        int result = this.compare2D(shape1, shape2);
        if (result > 0) {
            System.out.println("Первая фигура больше второй по площади");
        } else if (result < 0) {
            System.out.println("Вторая фигура больше первой по площади");
        } else {
            System.out.println("Фигуры равны по площади");
        }
    }

    public void printComparison(IShape3D shape1, IShape3D shape2) {
        int result = this.compare3D(shape1, shape2);
        if (result > 0) {
            System.out.println("Первая фигура больше второй по объему");
        } else if (result < 0) {
            System.out.println("Вторая фигура больше первой по объему");
        } else {
            System.out.println("Фигуры равны по объему");
        }
    }
}