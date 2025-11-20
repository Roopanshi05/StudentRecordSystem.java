
import java.util.*;

class Person {

    String name;
}

class Student extends Person {

    int rollNo;
    String course;
    double marks;
    char grade;

    // Default Constructor
    public Student() {
        rollNo = 0;
        name = "";
        course = "";
        marks = 0.0;
        grade = 'F';
    }

    // Parameterized Constructor
    public Student(int rollNo, String name, String course, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    // Input details
    public void inputDetails(Scanner sc) {
        System.out.print("Enter Roll No: ");
        rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Course: ");
        course = sc.nextLine();

        System.out.print("Enter Marks: ");
        marks = sc.nextDouble();

        calculateGrade();
    }

    // Grade calculation based on marks
    public void calculateGrade() {
        if (marks >= 90) {
            grade = 'A'; 
        }else if (marks >= 75) {
            grade = 'B'; 
        }else if (marks >= 60) {
            grade = 'C'; 
        }else {
            grade = 'D';
        }
    }

    // Display details
    public void displayDetails() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
        System.out.println("-------------------------");
    }
}

public class StudentRecordSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();

        int choice = 0;

        while (choice != 3) {
            System.out.println("\n===== Student Record Menu =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Student s = new Student();
                    s.inputDetails(sc);
                    list.add(s);
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (list.size() == 0) {
                        System.out.println("No records available.");
                    } else {
                        for (Student st : list) {
                            st.displayDetails();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting the application. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}
