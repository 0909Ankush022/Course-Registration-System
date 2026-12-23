import java.util.ArrayList;
public class Student extends Person {
    private String department;
    private int semester;
    private ArrayList<String> completedCourses = new ArrayList<>();

    public Student(String id, String name, String department, int semester) {
        super(id, name);
        this.department = department;
        this.semester = semester;
    }

    public String getDepartment() { return department; }
    public int getSemester()      { return semester; }
    public ArrayList<String> getCompletedCourses() { return completedCourses; }

    public void addCompletedCourse(String courseCode) {
        if (!completedCourses.contains(courseCode)) {
            completedCourses.add(courseCode);
        }
    }

    public boolean hasCompleted(String courseCode) {
        return completedCourses.contains(courseCode);
    }

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + department + " | Semester: " + semester);
    }
}