public class Square extends Shape {
    private final double side;

    public Square(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Side must be greater than 0");
        }
        this.side = side;
    }

    @Override
    public String getName() { return "Square"; }

    @Override
    public double getArea() { return side * side; }

    @Override
    public String getDimensions() { return "side = " + side; }
}
