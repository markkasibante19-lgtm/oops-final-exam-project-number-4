import java.util.ArrayList;

public class LookupDemo {
    public static void main(String[] args) {
        ArrayList<StudentRecord> students = new ArrayList<>();
        students.add(new StudentRecord(101, "Amina", 85.5));
        students.add(new StudentRecord(102, "Brian", 72.0));
        students.add(new StudentRecord(103, "Carol", 48.0));
        students.add(new StudentRecord(104, "David", 63.5));
        students.add(new StudentRecord(105, "Eve",   91.0));

        int targetId = 103;
        StudentRecord found = findById(students, targetId);
        System.out.println("Searching for ID " + targetId + "...");
        if (found != null) { System.out.println("MATCH FOUND:"); found.display(); }
        else System.out.println("Record with ID " + targetId + " not found.");

        targetId = 999;
        found = findById(students, targetId);
        System.out.println("\nSearching for ID " + targetId + "...");
        if (found != null) { System.out.println("MATCH FOUND:"); found.display(); }
        else System.out.println("Record with ID " + targetId + " not found.");
    }

    public static StudentRecord findById(ArrayList<StudentRecord> list, int id) {
        for (StudentRecord s : list) if (s.getId() == id) return s;
        return null;
    }
}
