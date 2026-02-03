import java.util.ArrayList;
import java.util.Scanner;

// Helper class to store student data
class Student {
    String id, name;
    double avg;
    String remark;

    public Student(String id, String name, double[] grades) {
        this.id = id;
        this.name = name;
        // Calculate average
        double sum = 0;
        for (double g : grades) sum += g;
        this.avg = sum / 3.0;
        
        // Determine Remark
        if (this.avg >= 90) this.remark = "Excellent";
        else if (this.avg >= 80) this.remark = "Very Good";
        else if (this.avg >= 70) this.remark = "Good";
        else if (this.avg >= 60) this.remark = "Needs Improvement";
        else this.remark = "Fail";
    }

    public void displayRow() {
        // Formats the output into neat columns
        System.out.printf("%-10s %-20s %-10.2f %-15s\n", id, name, avg, remark);
    }
}

// Main class must be named "Main" to match Jvdroid's default "Main.java" file
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n--- STUDENT GRADE SYSTEM ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                addStudentEntry(sc, students);
            } else if (choice.equals("2")) {
                displayRecords(students);
            } else if (choice.equals("3")) {
                System.out.println("Exiting program...");
                break;
            } else {
                System.out.println("Invalid option. Try again.");
            }
        }
    }

    static void addStudentEntry(Scanner sc, ArrayList<Student> list) {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        
        double[] grades = new double[3];
        for (int i = 0; i < 3; i++) {
            while (true) {
                try {
                    System.out.print("Grade for Subject " + (i + 1) + " (0-100): ");
                    double g = Double.parseDouble(sc.nextLine());
                    if (g >= 0 && g <= 100) {
                        grades[i] = g;
                        break;
                    }
                    System.out.println("Error: Please enter a score between 0 and 100.");
                } catch (Exception e) {
                    System.out.println("Error: Please enter a valid number.");
                }
            }
        }
        list.add(new Student(id, name, grades));
        System.out.println("Student added successfully!");
    }

    static void displayRecords(ArrayList<Student> list) {
        if (list.isEmpty()) {
            System.out.println("No records to display.");
            return;
        }
        System.out.println("\n------------------------------------------------------------");
        System.out.printf("%-10s %-20s %-10s %-15s\n", "ID", "Name", "Average", "Remark");
        System.out.println("------------------------------------------------------------");
        for (Student s : list) {
            s.displayRow();
        }
        System.out.println("------------------------------------------------------------");
    }
}