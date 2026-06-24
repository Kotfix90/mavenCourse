package libs.geometry;

import static java.lang.Math.PI;

public class Circle implements IShape {
    private final float radius;

    public Circle(float inpRadius){
        radius = inpRadius;
    }

    // Вычисление окружности
    public float getCircleLength(){
        return 2 * (float)PI * radius;
    }

    // Вычисление площади круга
    public float getArea(){
        return  (float)(PI * Math.pow(radius,2));
    }
}
