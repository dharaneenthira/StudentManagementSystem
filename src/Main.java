import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {
            System.out.println("\n1.Add  2.Display  3.Search  4.Exit");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter ID, Name, Age, Dept:");
                    int id = sc.nextInt();
                    String name = sc.next();
                    int age = sc.nextInt();
                    String dept = sc.next();

                    service.addStudent(new Student(id, name, age, dept));
                    break;

                case 2:
                    service.displayStudents();
                    break;

                case 3:
                    System.out.println("Enter ID to search:");
                    int sid = sc.nextInt();

                    Student s = service.searchStudent(sid);
                    if (s != null) {
                        System.out.println("Student Found: " + s);
                    } else {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 4:
                    System.exit(0);
            }
        }
    }
}
