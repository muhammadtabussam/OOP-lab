
interface Draw {
    void draw();
}
interface Shape extends Draw {
    String shapeType();
    double calculateArea();
}
class Rectangle implements Shape {
     double length;
     double width;
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    public void draw() {
        System.out.println();
    }
    public String shapeType() {
        return "Rectangle";
    }
    public double calculateArea() {
        return length * width;
    }
}
class Circle implements Shape {
     double radius;
     double PI = 3.14;

    Circle(double radius) {
        this.radius = radius;
    }

    public void draw() {
        System.out.println();
    }

    public String shapeType() {
        return "Circle";
    }

    public double calculateArea() {
        return PI * radius * radius;
    }
}
class Square implements Shape {
    private double length;
    private double width;

    Square(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public void draw() {
        System.out.println();
    }

    public String shapeType() {
        return "Square";
    }
    public double calculateArea() {
        return length * width;
    }
}
public class drawmain {
    public static void main(String[] args) {
        Shape rectangle = new Rectangle(5, 3);
        Shape circle = new Circle(4);
        Shape square = new Square(4, 4);
        rectangle.draw();
        System.out.println(" Area: " + rectangle.calculateArea());
        circle.draw();
        System.out.println(" Area: " + circle.calculateArea());
        square.draw();
        System.out.println( " Area: " + square.calculateArea());
    }
}