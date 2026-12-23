import java.util.ArrayList;
import java.util.HashMap;

public class RegistrationSystem {

    private HashMap<String, Student> students = new HashMap<>();
    private HashMap<String, Course> courses = new HashMap<>();
    private ArrayList<Registration> registrations = new ArrayList<>();

    // ---------- Student management ----------

    public void addStudent(Student s) throws RegistrationException {
        if (students.containsKey(s.getId())) {
            throw new RegistrationException(
                "Student ID " + s.getId() + " already exists.");
        }
        students.put(s.getId(), s);
    }

    public Student findStudent(String id) {
        return students.get(id);          // returns null if not found
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students.values()) {
            s.displayInfo();
            System.out.println("-----");
        }
    }

    // ---------- Course management ----------

    public void addCourse(Course c) throws RegistrationException {
        if (courses.containsKey(c.getCode())) {
            throw new RegistrationException(
                "Course code " + c.getCode() + " already exists.");
        }
        courses.put(c.getCode(), c);
    }

    public Course findCourse(String code) {
        return courses.get(code);
    }

    public void displayAllCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        for (Course c : courses.values()) {
            c.displayInfo();
        }
    }
}