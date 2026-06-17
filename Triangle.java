// 1. The Custom Exception (Remove 'public' so it fits in one file)
class InvalidShapeException extends RuntimeException {
    public InvalidShapeException(String message) {
        super(message);
    }
}

// 2. The Abstract Superclass (Remove 'public')
abstract class Shape {
    protected String color = "white";
    protected boolean filled;

    public Shape() { }
    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public abstract double getArea();
    public abstract double getPerimeter();
    public abstract void resize(double factor);

    @Override
    public String toString() {
        return "Shape[color=" + color + ", filled=" + filled + "]";
    }
}

// 3. Concrete Subclasses (Remove 'public')
class Circle extends Shape {
    private double radius;

    public Circle(double radius, String color, boolean filled) {
        super(color, filled);
        if (radius <= 0) throw new InvalidShapeException("Radius must be greater than zero.");
        this.radius = radius;
    }

    @Override public double getArea() { return Math.PI * radius * radius; }
    @Override public double getPerimeter() { return 2 * Math.PI * radius; }
    @Override
    public void resize(double factor) {
        if (factor <= 0) throw new InvalidShapeException("Resize factor must be positive.");
        this.radius *= factor;
    }
    @Override public String toString() { return "Circle[" + super.toString() + ", radius=" + radius + "]"; }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height, String color, boolean filled) {
        super(color, filled);
        if (width <= 0 || height <= 0) throw new InvalidShapeException("Dimensions must be positive.");
        this.width = width;
        this.height = height;
    }

    @Override public double getArea() { return width * height; }
    @Override public double getPerimeter() { return 2 * (width + height); }
    @Override
    public void resize(double factor) {
        if (factor <= 0) throw new InvalidShapeException("Resize factor must be positive.");
        this.width *= factor;
        this.height *= factor;
    }
    @Override public String toString() { return "Rectangle[" + super.toString() + ", width=" + width + ", height=" + height + "]"; }
}

class Triangle extends Shape {
    private double side1, side2, side3;

    public Triangle(double side1, double side2, double side3, String color, boolean filled) {
        super(color, filled);
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) throw new InvalidShapeException("Sides must be positive.");
        if ((side1 + side2 <= side3) || (side1 + side3 <= side2) || (side2 + side3 <= side1)) {
            throw new InvalidShapeException("The given sides do not form a valid triangle.");
        }
        this.side1 = side1; this.side2 = side2; this.side3 = side3;
    }

    @Override
    public double getArea() {
        double s = getPerimeter() / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }
    @Override public double getPerimeter() { return side1 + side2 + side3; }
    @Override
    public void resize(double factor) {
        if (factor <= 0) throw new InvalidShapeException("Resize factor must be positive.");
        this.side1 *= factor; this.side2 *= factor; this.side3 *= factor;
    }
    @Override public String toString() { return "Triangle[" + super.toString() + ", side1=" + side1 + ", side2=" + side2 + ", side3=" + side3 + "]"; }
}

// 4. THE MAIN PUBLIC DRIVER CLASS (Must match the file name)
public class ShapeDemo {
    public static void printAreas(Shape[] shapes) {
        System.out.println("\n--- Displaying Shape Areas (Dynamic Binding) ---");
        for (Shape s : shapes) {
            System.out.printf("%s has Area: %.2f%n", s.getClass().getSimpleName(), s.getArea());
        }
    }

    public static Shape largest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) return null;
        Shape maxShape = shapes;
        for (int i = 1; i < shapes.length; i++) {
            if (shapes[i].getArea() > maxShape.getArea()) maxShape = shapes[i];
        }
        return maxShape;
    }

    public static void main(String[] args) {
        try {
            System.out.println("Attempting to create an invalid triangle (sides: 1, 2, 10)...");
            Triangle invalidTriangle = new Triangle(1, 2, 10, "Red", true);
        } catch (InvalidShapeException e) {
            System.out.println("Caught Expected Exception: " + e.getMessage());
        }

        [span_1](start_span)[span_2](start_span)Shape[] shapes = new Shape[3];
        shapes = new Circle(5, "Blue", true);
        [cite_start]shapes[1] = new Rectangle(4, 6, "Green", false);
        [cite_start]shapes[2] = new Triangle(3, 4, 5, "Yellow", true);

        printAreas(shapes);
        System.out.println("\nLargest Shape initially: " + largest(shapes));

        System.out.println("\nResizing all shapes by a factor of 2.0...");
        for (Shape s : shapes) { s.resize(2.0); }

        printAreas(shapes);
        System.out.println("\nLargest Shape after resize: " + largest(shapes));
    }
}
public abstract class Shape {
    protected String color = "white";
    protected boolean filled;

    public Shape() {
    }

    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public abstract double getArea();
    public abstract double getPerimeter();
    public abstract void resize(double factor); // scales the dimensions

    @Override
    public String toString() {
        return "Shape[color=" + color + ", filled=" + filled + "]";
    }
}
public class Circle extends Shape {
    private double radius;

    public Circle(double radius, String color, boolean filled) {
        super(color, filled);
        if (radius <= 0) {
            throw new InvalidShapeException("Radius must be greater than zero.");
        }
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be positive.");
        }
        this.radius *= factor;
    }

    @Override
    public String toString() {
        return "Circle[" + super.toString() + ", radius=" + radius + "]";
    }
}
public class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height, String color, boolean filled) {
        super(color, filled);
        if (width <= 0 || height <= 0) {
            throw new InvalidShapeException("Width and height must be greater than zero.");
        }
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be positive.");
        }
        this.width *= factor;
        this.height *= factor;
    }

    @Override
    public String toString() {
        return "Rectangle[" + super.toString() + ", width=" + width + ", height=" + height + "]";
    }
}
