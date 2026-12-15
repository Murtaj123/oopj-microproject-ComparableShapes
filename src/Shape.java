/**
 * Parent (abstract) class of every shape.
 * "implements Comparable<Shape>" is the interface that lets shapes
 * be compared with each other. compareTo() compares by AREA.
 */
public abstract class Shape implements Comparable<Shape> {

    // Every child class must provide these two methods
    public abstract String getName();
    public abstract double getArea();

    // Short description of the dimensions, e.g. "radius = 5.0"
    public abstract String getDimensions();

    /**
     * Returns negative if this shape is smaller than 'other',
     * zero if equal, positive if this shape is bigger.
     */
    @Override
    public int compareTo(Shape other) {
        return Double.compare(this.getArea(), other.getArea());
    }

    @Override
    public String toString() {
        return String.format("%-10s %-28s Area = %10.2f",
                getName(), getDimensions(), getArea());
    }
}
