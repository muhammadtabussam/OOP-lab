
abstract class marks {
    abstract double getpercentage();
}

class A extends marks {
    double marks;
    A(int a, int b, int c) {
        marks = a + b + c;
    }
    double getmarks() {
        return marks;
    }
    double getpercentage() {
        return (marks / 300) * 100;
    }
}

class B extends marks {
    double marks;
    B(int a, int b, int c, int d) {
        marks = a + b + c + d;
    }
    double getmarks() {
        return marks;
    }
    double getpercentage() {
        return (marks / 400) * 100;
    }
}

public class percentage {
    public static void main(String[] args) {
        B b1 = new B(67, 78, 88, 56);
        A a1 = new A(55, 78, 90);
        System.out.println("B percentage: " + b1.getpercentage());
        System.out.println("B marks: " + b1.getmarks());
        System.out.println("A percentage: " + a1.getpercentage());
        System.out.println("A marks: " + a1.getmarks());
    }
}
