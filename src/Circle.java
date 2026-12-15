public class Circle extends Shape {
    private final double radius;

    public Circle(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be greater than 0");
        }
        this.radius = radius;
    }

    @Override
    public String getName() { return "Circle"; }

    @Override
    public double getArea() { return Math.PI * radius * radius; }

    @Override
    public String getDimensions() { return "radius = " + radius; }
}
