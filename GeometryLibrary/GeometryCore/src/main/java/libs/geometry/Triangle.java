package libs.geometry;

public class Triangle implements IShape{

    private final float sideA;
    private final float sideB;
    private final float sideC;
    
    public Triangle(float inpSideA, float inpSideB, float inpSideC){

        sideA = inpSideA;
        sideB = inpSideB;
        sideC = inpSideC;

        if (!checkExistance()){
            throw new IllegalArgumentException(String.format("\nТреугольник со сторонами %.2f, %.2f, %.2f не существует!",
                    inpSideA, inpSideB, inpSideC));
        }
    }

    private boolean checkExistance(){
        if (sideA < sideB+sideC && sideB < sideA+sideC && sideC < sideB+sideA){
            return true;
        }
        return false;
    }

    public float getPerimeter(){
        return sideA + sideB + sideC;
    }
    // Нахождение площади по формуле Герона
    public float getArea(){
        float halfPerimeter = getPerimeter()/2.f;
        return (float) Math.sqrt( halfPerimeter*(halfPerimeter-sideA)*(halfPerimeter-sideB)*(halfPerimeter-sideC));
    }
}
