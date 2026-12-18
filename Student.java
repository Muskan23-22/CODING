interface Exam
{
    void displayResult();
}

class Person
{
    String name;

    Person(String name)
    {
        this.name = name;
    }

    void display()
    {
        System.out.println("Name: " + name);
    }
}

class Student extends Person implements Exam
{
    int roll;
    double marks;

    static String college = "Amity University Patna";

    // Constructor overloading
    Student(String name, int roll)
    {
        super(name);
        this.roll = roll;
        this.marks = 0;
    }

    Student(String name, int roll, double marks)
    {
        super(name);
        this.roll = roll;
        this.marks = marks;
    }

    // Method overloading
    void show()
    {
        System.out.println("Student Details:");
    }

    void show(String course)
    {
        System.out.println("Course: " + course);
    }

    // Method overriding
    @Override
    void display()
    {
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
        System.out.println("Marks: " + marks);
    }

    // Interface method
    public void displayResult()
    {
        if (marks >= 40)
            System.out.println("Result: Pass");
        else
            System.out.println("Result: Fail");
    }

    // Static method
    static void displayCollege()
    {
        System.out.println("College: " + college);
    }
}

class StudentDemo
{
    public static void main(String[] args)
    {
        Student s1 = new Student("Muskan", 101, 85.5);

        s1.show();
        s1.display();
        s1.show("MCA");
        s1.displayResult();

        Student.displayCollege();
    }
}