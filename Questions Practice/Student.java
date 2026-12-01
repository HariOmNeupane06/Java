/*
Write a Java program to create a class called Student with the following instance variables:
- name
- rollNo
- marks
Requirements:
1. Create a parameterized constructor to initialize all three variables.
2. Create a method called display() to print student details.
3. Create two objects with different student information.
4. Display the details of both students.

*/

// import javax.print.DocFlavor.STRING;

public class Student {

    String name;
    int roll_no;
    double marks;

    // parameterized constructor
    public Student(String name, int roll_no, double marks) {
        this.name = name;
        this.roll_no = roll_no;
        this.marks = marks;
    }

    public static void main(String[] args) {
        Student s = new Student("Ram", 1, 80.45);
        System.out.println("\nName: " + s.name + "\nRoll no: " + s.roll_no + "\nmarks" + s.marks);

    }

}
