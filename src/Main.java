import java.util.Scanner;

/**
 * Micro Project 51: Comparable Shapes
 * Menu-driven program that sorts mixed shapes by area using Comparable.
 */
public class Main {

    static final int MAX_SHAPES = 20;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n========== COMPARABLE SHAPES ==========");
            System.out.println("1. Run demo (sample shapes)");
            System.out.println("2. Enter my own shapes and sort them");
            System.out.println("3. Compare two shapes");
            System.out.println("4. Exit");
            choice = InputHelper.readInt(sc, "Enter your choice (1-4): ", 1, 4);

            switch (choice) {
                case 1:
                    runDemo();
                    break;
                case 2:
                    sortUserShapes(sc);
                    break;
                case 3:
                    compareTwoShapes(sc);
                    break;
                case 4:
                    System.out.println("Thank you. Goodbye!");
                    break;
            }
        } while (choice != 4);

        sc.close();
    }

    // Option 1: fixed array of mixed shapes
    static void runDemo() {
        Shape[] shapes = {
            new Circle(5),
            new Rectangle(4, 6),
            new Triangle(3, 8),
            new Square(7),
            new Circle(2),
            new Rectangle(10, 9)
        };

        System.out.println("\nBefore sorting:");
        ShapeSorter.printShapes(shapes, shapes.length);

        ShapeSorter.sortAscending(shapes, shapes.length);

        System.out.println("\nAfter sorting (smallest to largest):");
        ShapeSorter.printShapes(shapes, shapes.length);
    }

    // Option 2: user enters shapes, then they are sorted
    static void sortUserShapes(Scanner sc) {
        int n = InputHelper.readInt(sc, "How many shapes (2-" + MAX_SHAPES + ")? ", 2, MAX_SHAPES);
        Shape[] shapes = new Shape[MAX_SHAPES];

        for (int i = 0; i < n; i++) {
            System.out.println("\nShape " + (i + 1) + " of " + n + ":");
            shapes[i] = readShape(sc);
        }

        System.out.println("\nBefore sorting:");
        ShapeSorter.printShapes(shapes, n);

        ShapeSorter.sortAscending(shapes, n);

        System.out.println("\nAfter sorting (smallest to largest):");
        ShapeSorter.printShapes(shapes, n);
    }

    // Option 3: compare two shapes using compareTo
    static void compareTwoShapes(Scanner sc) {
        System.out.println("\nFirst shape:");
        Shape a = readShape(sc);
        System.out.println("\nSecond shape:");
        Shape b = readShape(sc);

        int result = a.compareTo(b);
        System.out.println("\n" + a);
        System.out.println(b);
        if (result < 0) {
            System.out.println("Result: First shape is SMALLER than the second.");
        } else if (result > 0) {
            System.out.println("Result: First shape is BIGGER than the second.");
        } else {
            System.out.println("Result: Both shapes have the SAME area.");
        }
    }

    // Asks which type of shape and its dimensions, returns the new object
    static Shape readShape(Scanner sc) {
        System.out.println("  1. Circle   2. Rectangle   3. Triangle   4. Square");
        int type = InputHelper.readInt(sc, "  Choose shape type (1-4): ", 1, 4);

        switch (type) {
            case 1:
                return new Circle(InputHelper.readPositive(sc, "  Radius: "));
            case 2:
                double l = InputHelper.readPositive(sc, "  Length: ");
                double w = InputHelper.readPositive(sc, "  Width: ");
                return new Rectangle(l, w);
            case 3:
                double b = InputHelper.readPositive(sc, "  Base: ");
                double h = InputHelper.readPositive(sc, "  Height: ");
                return new Triangle(b, h);
            default:
                return new Square(InputHelper.readPositive(sc, "  Side: "));
        }
    }
}
