import java.util.ArrayList;

public class AllRecordsAndLoop {
    public static void main(String[] args) {
        ArrayList<StudentRecord> students = new ArrayList<>();
        students.add(new StudentRecord(101, "Amina", 85.5));
        students.add(new StudentRecord(102, "Brian", 72.0));
        students.add(new StudentRecord(103, "Carol", 48.0));
        students.add(new StudentRecord(104, "David", 63.5));
        students.add(new StudentRecord(105, "Eve",   91.0));

        System.out.println("=== TRAVERSAL WITH INDEXED FOR LOOP ===");
        for (int i = 0; i < students.size(); i++) students.get(i).display();

        System.out.println("\n=== TRAVERSAL WITH ENHANCED FOR-EACH LOOP ===");
        for (StudentRecord s : students) s.display();

        System.out.println("\nTotal records stored: " + students.size());
    }
}
