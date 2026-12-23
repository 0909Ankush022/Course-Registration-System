public class Test {
    public static void main(String[] args) {
        RegistrationSystem sys = new RegistrationSystem();

        try {
            sys.addStudent(new Student("101", "Ankush", "IT", 3));
            sys.addStudent(new Student("102", "Rahul", "CSE", 3));
            sys.addCourse(new Course("CS101", "Programming", 4, "", 2));
            sys.addCourse(new Course("CS201", "Data Structures", 4, "CS101", 2));

            sys.addStudent(new Student("101", "Duplicate", "IT", 3)); // should fail
        } catch (RegistrationException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n--- Students ---");
        sys.displayAllStudents();

        System.out.println("\n--- Courses ---");
        sys.displayAllCourses();

        System.out.println("\nSearch 102: " + sys.findStudent("102").getName());
        System.out.println("Search 999: " + sys.findStudent("999"));
    }
}