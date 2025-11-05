// Main.java
// Program by Ananya Bisht

// Base class: Student
class Student {
    String name;
    int rollNo;

    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }
}

// Derived class: BCAStudent (inherits from Student)
class BCAStudent extends Student {
    int semester;

    BCAStudent(String name, int rollNo, int semester) {
        super(name, rollNo); // calling parent constructor
        this.semester = semester;
    }

    // Method to display student details
    void displayDetails() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo + ", Semester: " + semester);
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        System.out.println("Program by: Ananya Bisht\n");

        // Create an array of 3 BCAStudent objects
        BCAStudent[] students = new BCAStudent[3];

        // Initialize the array
        students[0] = new BCAStudent("Ananya Bisht", 101, 3);
        students[1] = new BCAStudent("Rohan Sharma", 102, 2);
        students[2] = new BCAStudent("Trisha Mehta", 103, 1);

        // Use a for loop to print student details
        System.out.println("BCA Student Details:");
        for (int i = 0; i < students.length; i++) {
            students[i].displayDetails();
        }

        // Demonstrate exception handling
        try {
            System.out.println("\nTrying to access an invalid index:");
            System.out.println(students[5].name); // This will cause ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception caught: " + e);
        }

        try {
            System.out.println("\nTrying to convert invalid number:");
            int num = Integer.parseInt("ABC"); // This will cause NumberFormatException
        } catch (NumberFormatException e) {
            System.out.println("Exception caught: " + e);
        }
    }
}
