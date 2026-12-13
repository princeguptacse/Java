import java.util.ArrayList;
import java.util.List;

class Student {
    private final int id;
    private final String name;
    private final List<Integer> marks;

    Student(int id, String name, List<Integer> marks) {
        this.id = id;
        this.name = name;
        this.marks = new ArrayList<>(marks);
    }

    double averageMarks() {
        if (marks.isEmpty()) {
            return 0.0;
        }
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return (double) total / marks.size();
    }

    String grade() {
        double avg = averageMarks();
        if (avg >= 90) return "A+";
        if (avg >= 80) return "A";
        if (avg >= 70) return "B";
        if (avg >= 60) return "C";
        return "D";
    }

    void printReport() {
        System.out.printf("ID: %d | Name: %-12s | Avg: %.2f | Grade: %s%n",
                id, name, averageMarks(), grade());
    }
}

public class StudentRecordSystem {
    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student(101, "Prince", List.of(92, 88, 95, 91)),
                new Student(102, "Aarav", List.of(78, 82, 74, 80)),
                new Student(103, "Diya", List.of(85, 89, 84, 87))
        );

        System.out.println("=== Student Performance Report ===");
        for (Student student : students) {
            student.printReport();
        }
    }
}
