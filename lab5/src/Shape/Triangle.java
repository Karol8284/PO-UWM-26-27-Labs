package Shape;

public class Triangle extends Shape {
    private double x = 14.5;

    @Override
    protected double area() {
        return 3 * x *x / 4;
    }

    @Override
    protected String getName() {
        return super.getName();
    }
}
