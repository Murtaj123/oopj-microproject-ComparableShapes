/**
 * Helper class that sorts and prints an array of shapes.
 * The sorting is written by hand (bubble sort) so you can see
 * exactly where compareTo() is used.
 */
public class ShapeSorter {

    // Sorts the first 'count' shapes from smallest area to largest area
    public static void sortAscending(Shape[] shapes, int count) {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - 1 - i; j++) {
                // compareTo > 0 means shapes[j] is bigger, so swap them
                if (shapes[j].compareTo(shapes[j + 1]) > 0) {
                    Shape temp = shapes[j];
                    shapes[j] = shapes[j + 1];
                    shapes[j + 1] = temp;
                }
            }
        }
    }

    // Prints the first 'count' shapes as a numbered list
    public static void printShapes(Shape[] shapes, int count) {
        for (int i = 0; i < count; i++) {
            System.out.printf("%2d. %s%n", i + 1, shapes[i]);
        }
    }
}
