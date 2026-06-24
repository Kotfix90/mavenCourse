package libs.geometry;

public class Cube implements IShape3D {
    private final float side;

    public Cube(float side) {
        this.side = side;
    }

    @Override
    public float getVolume() {
        return (float) Math.pow(side, 3);
    }

    @Override
    public float getSurfaceArea() {
        return 6 * (float) Math.pow(side, 2);
    }
}
