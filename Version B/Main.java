import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager sm = new StudentManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== STUDENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All");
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
                    sm.displayAll();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    sm.deleteStudent(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    sm.searchStudent(sc.nextInt());
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    int uid = sc.nextInt();

                    System.out.print("New Name: ");
                    String n = sc.next();

                    System.out.print("New Age: ");
                    int a = sc.nextInt();

                    sm.updateStudent(uid, n, a);
                    break;

                case 6:
                    System.out.println("Exiting... 👋");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice ❌");
            }
        }
    }
}