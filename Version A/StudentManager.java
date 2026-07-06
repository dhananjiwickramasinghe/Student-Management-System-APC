import java.util.ArrayList;

public class StudentManager {
    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public void addStudent(Student s) {
    students.add(s);
    System.out.println("Student record has been added successfully.");
}

    public void deleteStudent(int id) {
    boolean removed = students.removeIf(s -> s.id == id);

    if (removed) {
        System.out.println("Student record removed successfully!");
    } else {
        System.out.println("No student found with ID: " + id);
    }
}

    public void searchStudent(int id) {
    boolean found = false;

    for (Student s : students) {
        if (s.id == id) {
            s.display();
            found = true;
        }
    }

    if (!found) {
        System.out.println("No student found with ID: " + id);
    }
}
}