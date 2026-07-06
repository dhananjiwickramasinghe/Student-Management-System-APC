import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager sm = new StudentManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Show Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Search Student");
            System.out.println("5. Update Student");
            System.out.println("6. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();

                    System.out.print("Name: ");
                    String name = sc.next();

                    System.out.print("Age: ");
                    int age = sc.nextInt();

                    sm.addStudent(new Student(id, name, age));
                    break;

                case 2:
                    sm.showStudents();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int did = sc.nextInt();
                    sm.deleteStudent(did);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int sid = sc.nextInt();
                    sm.searchStudent(sid);
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    int uid = sc.nextInt();

                    System.out.print("New Name: ");
                    String newName = sc.next();

                    System.out.print("New Age: ");
                    int newAge = sc.nextInt();

                    sm.updateStudent(uid, newName, newAge);
                    break;

                case 6:
                    System.out.println("Exiting system... ");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice ");
            }
        }
    }
}