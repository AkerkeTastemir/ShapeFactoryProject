/**
 * Example of Factory Method pattern with Shapes.
 * One file, easy to run in IntelliJ or any IDE.
 */
public class Main {

    // ===== Product interface =====
    interface Shape {
        double area();
        double perimeter();
        String name();
    }

    // ===== Concrete Products =====
    static class Circle implements Shape {
        private double radius;

        public Circle(double radius) {
            this.radius = radius;
        }

        @Override
        public double area() {
            return Math.PI * radius * radius;
        }

        @Override
        public double perimeter() {
            return 2 * Math.PI * radius;
        }

        @Override
        public String name() {
            return "Circle";
        }
    }

    static class Square implements Shape {
        private double side;

        public Square(double side) {
            this.side = side;
        }

        @Override
        public double area() {
            return side * side;
        }

        @Override
        public double perimeter() {
            return 4 * side;
        }

        @Override
        public String name() {
            return "Square";
        }
    }

    // ===== Creator (Factory) =====
    interface ShapeFactory {
        Shape createShape();
    }

    // ===== Concrete Factories =====
    static class CircleFactory implements ShapeFactory {
        private double radius;

        public CircleFactory(double radius) {
            this.radius = radius;
        }

        @Override
        public Shape createShape() {
            return new Circle(radius);
        }
    }

    static class SquareFactory implements ShapeFactory {
        private double side;

        public SquareFactory(double side) {
            this.side = side;
        }

        @Override
        public Shape createShape() {
            return new Square(side);
        }
    }

    // ===== Main method (Client) =====
    public static void main(String[] args) {
        // Create factories
        ShapeFactory circleFactory = new CircleFactory(5);
        ShapeFactory squareFactory = new SquareFactory(3);

        // Create shapes using factories
        Shape circle = circleFactory.createShape();
        Shape square = squareFactory.createShape();

        // Print results
        printShape(circle);
        printShape(square);
    }

    // Small helper method (Clean Code principle: small methods)
    private static void printShape(Shape shape) {
        System.out.println(shape.name() +
                " -> area = " + shape.area() +
                ", perimeter = " + shape.perimeter());
    }
}
