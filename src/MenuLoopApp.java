import java.util.ArrayList;
import java.util.Scanner;

public class MenuLoopApp {
    public static void main(String[] args) {
        ArrayList<StudentRecord> students = new ArrayList<>();
        students.add(new StudentRecord(101, "Amina", 85.5));
        students.add(new StudentRecord(102, "Brian", 72.0));
        students.add(new StudentRecord(103, "Carol", 48.0));
        students.add(new StudentRecord(104, "David", 63.5));
        students.add(new StudentRecord(105, "Eve",   91.0));

        Scanner input = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- STUDENT RECORDS MENU ---");
            System.out.println("1. Display all records");
            System.out.println("2. Lookup record by ID");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    for (StudentRecord s : students) s.display();
                    break;
                case 2:
                    System.out.print("Enter ID to search: ");
                    int id = input.nextInt();
                    StudentRecord match = null;
                    for (StudentRecord s : students)
                        if (s.getId() == id) { match = s; break; }
                    if (match != null) match.display();
                    else System.out.println("Record with ID " + id + " not found.");
                    break;
                case 3:
                    running = false;
                    System.out.println("Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        input.close();
    }
}
