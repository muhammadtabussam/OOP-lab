
class Student {
     String name;
     int age;
     String department;
       public void register() {
        this.name ="Default Name";
        this.age =18;
        this.department ="SE";
        System.out.println("Student registered with default values.");
    }
    public void register(String name) {
        this.name = name;
        this.age = 18;
        this.department = "SE";
        System.out.println("Student  name: " + name);
    }
        public void register(String name, int age) {
        this.name = name;
        this.age = age;
        this.department = "SE";
        System.out.println("Student  name: " + name );
        System.out.println( " student age: " + age);
    }
    public void register(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
        System.out.println("Student  name:" + name );
         System.out.println("stuudent  age: " + age );
         System.out.println(" student  department: " +department);
    }
    public void calculateGPA() {
    
    double totalPoints = 90.0; 
    double totalCredits = 30.0; 
     double gpa= totalPoints / totalCredits;
        System.out.println("Student GPA: " + gpa);
        
    }
}
class GraduateStudent extends Student {
    @Override
     public void calculateGPA() {
        double totalPoints = 90.0; 
    double totalCredits = 30.0; 
       double  gpa= totalPoints / totalCredits;
        System.out.println("Graduate Student GPA: " + gpa);
        
    }
}
public class st {
    public static void main(String[] args) {
            Student student1 = new Student();
        student1.register(); 
        student1.register("Ali");
        student1.register("ahad", 20);
        student1.register("shoaib", 22, "SE");
           Student student2 = new Student();
        student2.calculateGPA();
        GraduateStudent gradStudent = new GraduateStudent();
        gradStudent.calculateGPA();
    }
}
