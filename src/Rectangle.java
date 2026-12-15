public class Rectangle extends Shape {
    private final double length;
    private final double width;

    public Rectangle(double length, double width) {
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Length and width must be greater than 0");
        }
        this.length = length;
        this.width = width;
    }

    @Override
    public String getName() { return "Rectangle"; }

    @Override
    public double getArea() { return length * width; }

    @Override
    public String getDimensions() { return "length = " + length + ", width = " + width; }
}
