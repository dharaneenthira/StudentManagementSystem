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
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }
    public boolean deleteStudent(int id){
        for(Student s:list){
            if(s.getId()==id){
                list.remove(s);
                return true;
            }
        }
        return false;

    }
    public boolean updateStudent(int id,String name,int age,String dept){
        for(Student s:list){
            if(s.getId()==id){
                s.setName(name);
                s.setAge(age);
                s.setDept(dept);
                return true;

            }
        }
        return false;
    }
}


