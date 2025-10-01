import java.util.Scanner;
class Geometery {
    String shapeType;
    double area;
    Geometery() {
        shapeType = "NoShape";
        area = 0.0;
    }
    void show() {
        System.out.println("Shape Type: " + shapeType);
        System.out.println("Area: " + area);
    }
}
class Rectangle extends Geometery {
    int length;
    int width;
    Rectangle() {
    shapeType ="Rectangle";
    }
    void setLength(int length) {
        this.length = length;
    }
    int getLength() {
     return length;
    }
    void setWidth(int width) {
        this.width = width;
    }
    int getWidth() {
        return width;
    }
    void computeArea() {
        area = length * width;
    }
    void show() {
        super.show();
        System.out.println("Length: "+ length);
        System.out.println("Width: "+ width);
    }
}
class Cuboid extends Rectangle {
    int height;
    Cuboid(int length,int width,int height) {
        super();
        this.length =length;
        this.width =width;
        this.height =height;
        shapeType = "Cuboid";
    }
    void setHeight(int height) {
        this.height = height;
    }
    int getHeight() {
        return height;
    }
    void computeArea() {
        area =length*width*height;
    }
        void show() {
        super.show();
        System.out.println("Height:" + height);
    }
}
public class geometerymain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Rectangle rect = new Rectangle();
        System.out.println("Enter length  ");
        rect.setLength(sc.nextInt());
        System.out.println("Enter width ");
        rect.setWidth(sc.nextInt());
        rect.computeArea();
        rect.show();
        System.out.println("\nEnter length of cuboid: ");
        int length=sc.nextInt();
        System.out.println("Enter width of cuboid: ");
        int width=sc.nextInt();
        System.out.println("Enter height of cuboid: ");
        int height=sc.nextInt();
        Cuboid cuboid=new Cuboid(length, width, height);
        cuboid.computeArea();
        cuboid.show();

    
    }
}