package Shape;

public class Circle extends Shape {
    private double x;

    @Override
    protected double area() {
        return Math.PI * x * x;
    }

    @Override
    protected String getName() {
        return "Circle";
    }
}
