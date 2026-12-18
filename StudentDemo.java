interface Printable {
    void display();
}

class Person {
    String name;

    Person(String name) {
        this.name = name;
    }

    void show() {
        System.out.println("Name: " + name);
    }
}

class Student extends Person implements Printable {
    int roll;
    double marks;

    static int count = 0;

    // Constructor overloading
    Student() {
        super("Unknown");
        roll = 0;
        marks = 0;
        count++;
    }

    Student(String name, int roll, double marks) {
        super(name);
        this.roll = roll;
        this.marks = marks;
        count++;
    }

    // Method overloading
    void bonus(int b) {
        marks += b;
    }

    void bonus(double b) {
        marks += b;
    }

    // Method overriding
    @Override
    void show() {
        System.out.println("Student Name: " + name);
    }

    // Interface implementation
    public void display() {
        show();
        System.out.println("Roll: " + roll);
        System.out.println("Marks: " + marks);
    }

    // Static method
    static void totalStudents() {
        System.out.println("Total Students: " + count);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Aman", 101, 85);

        s1.display();

        System.out.println();

        s2.bonus(5);
        s2.bonus(2.5);
        s2.display();

        Student.totalStudents();
    }
}
