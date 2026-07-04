import java.util.ArrayList;

public class StudentManager {
    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public void showStudents() {
        for (Student s : students) {
            s.display();
        }
    }

    public void deleteStudent(int id) {
        students.removeIf(s -> s.id == id);
    }

    public void searchStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                s.display();
            }
        }
    }
}