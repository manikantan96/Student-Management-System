import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {
    private ArrayList<Student> students = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    public void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Student Grade: ");
        double grade = scanner.nextDouble();
        students.add(new Student(id, name, grade));
        System.out.println("✅ Student added successfully!\n");
    }

    public void removeStudent() {
        System.out.print("Enter Student ID to remove: ");
        int id = scanner.nextInt();
        boolean removed = students.removeIf(student -> student.getId() == id);
        if (removed) {
            System.out.println("✅ Student removed successfully!\n");
        } else {
            System.out.println("⚠ No student found with that ID.\n");
        }
    }

  
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠ No students to display.\n");
        } else {
            System.out.println("\n--- Student List ---");
            for (Student s : students) {
                System.out.println(s);
            }
            System.out.println();
        }
    }

    public void menu() {
        while (true) {
            System.out.println("=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Display All Students");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> removeStudent();
                case 3 -> displayStudents();
                case 4 -> {
                    System.out.println("👋 Exiting Program. Goodbye!");
                    return;
                }
                default -> System.out.println("⚠ Invalid option. Please try again.\n");
            }
        }
    }

    public static void main(String[] args) {
        StudentManagementSystem sms = new StudentManagementSystem();
        sms.menu();
    }
}
//Student class
class Student {
 private int id;
 private String name;
 private double grade;

 public Student(int id, String name, double grade) {
     this.id = id;
     this.name = name;
     this.grade = grade;
 }

 public int getId() {
     return id;
 }

 @Override
 public String toString() {
     return "ID: " + id + ", Name: " + name + ", Grade: " + grade;
 }
}