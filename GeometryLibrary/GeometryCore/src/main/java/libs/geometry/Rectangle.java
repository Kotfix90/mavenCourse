package libs.geometry;

public class Rectangle implements IShape{
    private final float width;
    private final float length;

    public Rectangle(float inpWidth, float inpLength){
        width = inpWidth;
        length = inpLength;
    }

    public float getPerimeter(){
        return (width+length)*2;
    }

    public float getArea(){
        return width*length;
    }
}
