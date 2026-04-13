import java.util.Scanner;

// Step 1: Create Base Person Class
class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void showRole() {
        System.out.println("I am a general person.");
    }
}

// Step 2: Create Teacher Class
class Teacher extends Person {
    String subject;
    double salary;

    public Teacher(String name, int age, String subject, double salary) {
        super(name, age);
        this.subject = subject;
        this.salary = salary;
    }

    @Override
    void showRole() {
        System.out.println("I am a Teacher. I teach students.");
        // Optional: You can also print their specific details here!
        System.out.println("   Details -> Name: " + name + " | Subject: " + subject + " | Salary: Rs." + salary);
    }
}

// Step 3: Create Student Class
class Student extends Person {
    int rollNumber;
    String course;

    public Student(String name, int age, int rollNumber, String course) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.course = course;
    }

    @Override
    void showRole() {
        System.out.println("I am a Student. I study subjects.");
        // Optional: You can also print their specific details here!
        System.out.println("   Details -> Name: " + name + " | Course: " + course + " | Roll No: " + rollNumber);
    }
}

// Main execution class
public class SchoolAdminSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Person[] people = new Person[2];

        System.out.println("=== School Administration System Setup ===");

        // --- TAKING INPUT FOR TEACHER ---
        System.out.println("\n--- Enter Teacher Details ---");
        System.out.print("Enter Name: ");
        String teacherName = scanner.nextLine();
        
        System.out.print("Enter Age: ");
        int teacherAge = scanner.nextInt();
        scanner.nextLine(); // Clear the newline character
        
        System.out.print("Enter Subject: ");
        String teacherSubject = scanner.nextLine();
        
        System.out.print("Enter Salary: ");
        double teacherSalary = scanner.nextDouble();
        scanner.nextLine(); // Clear the newline character

        // Creating the Teacher object with user input
        people[0] = new Teacher(teacherName, teacherAge, teacherSubject, teacherSalary);


        // --- TAKING INPUT FOR STUDENT ---
        System.out.println("\n--- Enter Student Details ---");
        System.out.print("Enter Name: ");
        String studentName = scanner.nextLine();
        
        System.out.print("Enter Age: ");
        int studentAge = scanner.nextInt();
        
        System.out.print("Enter Roll Number: ");
        int studentRoll = scanner.nextInt();
        scanner.nextLine(); // Clear the newline character
        
        System.out.print("Enter Course Name: ");
        String studentCourse = scanner.nextLine();

        // Creating the Student object with user input
        people[1] = new Student(studentName, studentAge, studentRoll, studentCourse);


        // --- DISPLAYING RESULTS (Polymorphism) ---
        System.out.println("\n=== Generating Role Information ===");
        
        // Iterating through the array to demonstrate Dynamic Method Dispatch
        for (Person p : people) {
            p.showRole(); 
            System.out.println("---------------------------------");
        }

        scanner.close(); // Always close the scanner when done
    }
}