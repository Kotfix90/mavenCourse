package libs.geometry;

public class RightTriangle extends Triangle implements IShape{

    private final float cat1;
    private final float cat2;

    public RightTriangle(float cat1, float cat2){
        super(cat1, cat2, (float)Math.sqrt(cat1*cat1+cat2*cat2));

        this.cat1 = cat1;
        this.cat2 = cat2;
    }

    @Override
    public float getPerimeter() {
        return (float)Math.sqrt(cat1*cat1+cat2*cat2)+cat1+cat2;
    }
    @Override
    public float getArea() {
        return cat1 * cat2 / 2;
    }
}
