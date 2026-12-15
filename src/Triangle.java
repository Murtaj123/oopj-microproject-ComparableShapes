public class Triangle extends Shape {
    private final double base;
    private final double height;

    public Triangle(double base, double height) {
        if (base <= 0 || height <= 0) {
            throw new IllegalArgumentException("Base and height must be greater than 0");
        }
        this.base = base;
        this.height = height;
    }

    @Override
    public String getName() { return "Triangle"; }

    @Override
    public double getArea() { return 0.5 * base * height; }

    @Override
    public String getDimensions() { return "base = " + base + ", height = " + height; }
}
