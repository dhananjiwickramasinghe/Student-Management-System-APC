import java.util.ArrayList;

public class StudentManager {
    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully ✔");
    }

    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students found ❌");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    public void deleteStudent(int id) {
        boolean removed = students.removeIf(s -> s.id == id);

        if (removed) {
            System.out.println("Student deleted ✔");
        } else {
            System.out.println("Student not found ❌");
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
            System.out.println("Student not found ❌");
        }
    }

    public void updateStudent(int id, String newName, int newAge) {
        boolean found = false;

        for (Student s : students) {
            if (s.id == id) {
                s.name = newName;
                s.age = newAge;
                found = true;
                System.out.println("Student updated ✔");
            }
        }

        if (!found) {
            System.out.println("Student not found ❌");
        }
    }
}