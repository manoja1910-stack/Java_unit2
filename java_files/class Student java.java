class Student {

    String name;
    int age;
    double marks;

    static String collegeName = "Christ University";

    Student() {
        name = "Unknown";
        age = 18;
        marks = 0.0;
    }

    Student(String n, int a, double m) {
        name = n;
        age = a;
        marks = m;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
        System.out.println("College: " + collegeName);

        checkPass();   // nested method call
    }

    void checkPass() {
        if (marks >= 50)
            System.out.println("Status: Pass");
        else
            System.out.println("Status: Fail");
    }

    static void updateCollege(String newName) {
        collegeName = newName;
    }
}

public class MainProgram {
    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student("Kush", 22, 88.5);

        Student.updateCollege("School of Engineering");

        s1.display();
        System.out.println();
        s2.display();
    }
}
