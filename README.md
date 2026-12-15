# oopj-microproject-51

**OOP with Java (1BCS302) - Micro-Project, Statement 51: Comparable Shapes**
Difficulty: Moderate

Dept. of CSE, B.L.D.E.A's V. P. Dr. P. G. Halakatti College of Engineering and Technology, Vijayapur.

## Team

| Name | USN | Class / Batch |
|------|-----|---------------|
| Murtaj M Mulla | 2BL25CS061 | Section A / Batch A2 |

## Problem statement (in our own words)

Different shapes (circle, rectangle, triangle, square) have different formulas for area, but we still want to
put them in **one array** and sort them from the smallest area to the largest.
To do this, every shape implements Java's `Comparable` interface, and `compareTo()` compares shapes by area.

The program is menu-driven and lets the user:

1. Run a demo with a ready-made array of mixed shapes.
2. Enter their own shapes, then see them sorted smallest-to-largest.
3. Compare any two shapes and see which one is bigger.

Bad input (letters, negative numbers, zero, wrong menu choices) never crashes the program. It shows a message and asks again.

## Objectives

1. Create an abstract class `Shape` that implements the `Comparable<Shape>` interface.
2. Write `compareTo()` so that shapes are compared by area.
3. Create child classes (`Circle`, `Rectangle`, `Triangle`, `Square`), each with its own area formula.
4. Store different shapes in a single `Shape[]` array and sort it using `compareTo()`.
5. Validate all input and print the result in a clean, readable list.

## OOP concepts used and where they appear

| Concept | Where it appears |
|---------|------------------|
| Interface | `Shape implements Comparable<Shape>` |
| Abstract class and abstract methods | `Shape` (`getName`, `getArea`, `getDimensions`) |
| Inheritance | `Circle`, `Rectangle`, `Triangle`, `Square` extend `Shape` |
| Polymorphism | One `Shape[]` array holds all shapes; `getArea()` and `compareTo()` work on any of them |
| Method overriding | `getArea()`, `getName()`, `getDimensions()`, `toString()`, `compareTo()` |
| Encapsulation | `private final` fields in every shape class |
| Constructors | Every shape validates its values in its constructor |
| Exception handling | `try/catch` in `InputHelper`; `IllegalArgumentException` in constructors |
| Arrays | `Shape[]` in `Main`; sorting in `ShapeSorter` |
| `for` and `while` loops | Sorting loops in `ShapeSorter`; input loops in `InputHelper` |
| `do-while` loop and `switch` | Menu in `Main.main()` |
| Static methods | `ShapeSorter`, `InputHelper` |

## Project structure

```
oopj-microproject-51/
|-- README.md
|-- src/
|   |-- Main.java          menu, demo, compare
|   |-- Shape.java         abstract class + Comparable
|   |-- Circle.java
|   |-- Rectangle.java
|   |-- Triangle.java
|   |-- Square.java
|   |-- ShapeSorter.java   sorting and printing
|   \-- InputHelper.java   safe input reading
|-- output/                sample runs of the program
|-- report/                project report
\-- .gitignore
```

## How to compile and run

Requires JDK 8 or later. From the repository folder:

```
javac -d out src/*.java
java -cp out Main
```

## Sample output (menu option 1)

```
Before sorting:
 1. Circle     radius = 5.0                 Area =      78.54
 2. Rectangle  length = 4.0, width = 6.0    Area =      24.00
 3. Triangle   base = 3.0, height = 8.0     Area =      12.00
 4. Square     side = 7.0                   Area =      49.00
 5. Circle     radius = 2.0                 Area =      12.57
 6. Rectangle  length = 10.0, width = 9.0   Area =      90.00

After sorting (smallest to largest):
 1. Triangle   base = 3.0, height = 8.0     Area =      12.00
 2. Circle     radius = 2.0                 Area =      12.57
 3. Rectangle  length = 4.0, width = 6.0    Area =      24.00
 4. Square     side = 7.0                   Area =      49.00
 5. Circle     radius = 5.0                 Area =      78.54
 6. Rectangle  length = 10.0, width = 9.0   Area =      90.00
```

Error cases (typing `abc`, `-5`, `1` when the count must be at least 2) are in `output/02_custom_shapes_and_errors.txt`.
