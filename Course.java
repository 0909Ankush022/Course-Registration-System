public class Course implements Displayable {

    private String code;
    private String name;
    private int credits;
    private String prerequisiteCode;   
    private int maxCapacity;
    private int enrolledCount;        

    public Course(String code, String name, int credits,
                  String prerequisiteCode, int maxCapacity) {
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.prerequisiteCode = prerequisiteCode;
        this.maxCapacity = maxCapacity;
        this.enrolledCount = 0;        
    }

    public String getCode()             { return code; }
    public String getName()             { return name; }
    public int getCredits()             { return credits; }
    public String getPrerequisiteCode() { return prerequisiteCode; }
    public int getMaxCapacity()         { return maxCapacity; }
    public int getEnrolledCount()       { return enrolledCount; }

    public boolean hasPrerequisite() {
        return prerequisiteCode != null && !prerequisiteCode.isEmpty();
    }

    public boolean hasSeat() {
        return enrolledCount < maxCapacity;
    }

    public void addEnrollment() {
        enrolledCount++;
    }

    @Override
    public void displayInfo() {
        String prereq = hasPrerequisite() ? prerequisiteCode : "None";
        System.out.println("Code: " + code + " | " + name
                + " | Credits: " + credits
                + " | Prerequisite: " + prereq
                + " | Seats: " + enrolledCount + "/" + maxCapacity);
    }
}