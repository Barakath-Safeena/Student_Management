package task1;

import java.util.*;
class Student{
	private int id;
	private String name;
private String grade;

public Student(int id,String name,String grade) {
	this.id=id;
	this.name=name;
	this.grade=grade;
}
public int getId() {
    return id;
}
@Override
public String toString() {
	return " | ID :"+id +" | NAME :"+name+" | GRADE :"+grade;
}


}
public class StudentManagement {
	private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);
    
    public static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Student Grade: ");
        String grade = sc.nextLine();

        students.add(new Student(id, name, grade));
        System.out.println("✅ Student added successfully!\n");
    }

    // Method to remove a student by ID
    public static void removeStudent() {
        System.out.print("Enter Student ID to remove: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        boolean removed = false;
        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                System.out.println("❌ Student removed successfully!\n");
                removed = true;
                break;
            }
        }

        if (!removed) {
            System.out.println("⚠️ Student not found!\n");
        }
    }

    // Method to display all students
    public static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠️ No students available.\n");
        } else {
            System.out.println("📋 Student List:");
            for (Student s : students) {
                System.out.println(s);
            }
            System.out.println();
        }
    }

    // Main method
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Display Students");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
            case 1:
                addStudent();
                break;
            case 2:
                removeStudent();
                break;
            case 3:
                displayStudents();
                break;
            case 0:
                System.out.println("🚪 Exiting... Goodbye!");
                break;
            default:
                System.out.println("⚠️ Invalid choice, try again.\n");
        }
        } while (choice != 0);

        sc.close();
    }
	
}
