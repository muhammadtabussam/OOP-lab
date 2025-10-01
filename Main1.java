class Person {
    String name = "Ali";
    String age = "17";
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
class Patient extends Person {
    String illness = "Cough";
    String prescribedMedicine = "Antibiotics";

    void displayDetails() {
        super.displayDetails();
        System.out.println("Illness: " + illness);
        System.out.println("Prescribed Medicine: " + prescribedMedicine);
    }
}

class MedicarePatient extends Person {
    String hospital = "QH";
    String ward = "Anatomy";
    String room = "B12";

    void displayDetails() {
        super.displayDetails();
        System.out.println("Hospital: " + hospital);
        System.out.println("Ward: " + ward);
        System.out.println("Room: " + room);
    }
}

class Main1 {
    public static void main(String[] args) {
        Person p1 = new Patient();
        p1.displayDetails();

        Person p2 = new MedicarePatient();
        p2.displayDetails();
    }
}