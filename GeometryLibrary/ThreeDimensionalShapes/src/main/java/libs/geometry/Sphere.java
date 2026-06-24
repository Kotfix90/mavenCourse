package libs.geometry;

import static java.lang.Math.PI;

public class Sphere implements IShape3D{
    private final float radius;

    public Sphere(float radius) {
        this.radius = radius;
    }

    @Override
    public float getVolume() {
        return (4.0f / 3.0f) * (float) PI * (float) Math.pow(radius, 3);
    }

    @Override
    public float getSurfaceArea() {
        return 4 * (float) PI * (float) Math.pow(radius, 2);
    }
}
