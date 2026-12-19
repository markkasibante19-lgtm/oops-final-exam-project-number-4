public class StudentRecord {
    private int id;
    private String name;
    private double marks;

    public StudentRecord(int id, String name, double marks) {
        this.id = id; this.name = name; this.marks = marks;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public double getMarks() { return marks; }

    public String evaluateGrade() {
        if (marks >= 80) return "A (Distinction)";
        else if (marks >= 70) return "B (Credit)";
        else if (marks >= 60) return "C (Pass)";
        else if (marks >= 50) return "D (Marginal Pass)";
        else return "F (Fail)";
    }
    public void display() {
        System.out.printf("ID: %-4d | Name: %-12s | Marks: %6.2f | Grade: %s%n",
                id, name, marks, evaluateGrade());
    }
}
