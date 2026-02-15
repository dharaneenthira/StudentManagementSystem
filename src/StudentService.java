import java.util.ArrayList;

public class StudentService {

    ArrayList<Student> list = new ArrayList<>();

    public void addStudent(Student s) {
        list.add(s);
    }

    public void displayStudents() {
        for (Student s : list) {
            System.out.println(s);
        }
    }

    // Day 5 Feature
    public Student searchStudent(int id) {
        for (Student s : list) {
            if (s.id() == id) {
                return s;
            }
        }
        return null;
    }
}


