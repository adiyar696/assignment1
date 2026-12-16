/**
 * Represents a university student with basic academic information.
 * All fields are private and can be accessed only through getters and setters
 * (encapsulation / data hiding).
 */
public class Student {

    public static final double HONORS_THRESHOLD = 3.5;
    public static final double MIN_GPA = 0.0;
    public static final double MAX_GPA = 4.0;

    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    /**
     * Creates a new student. GPA starts at 0.0 and credits at 0.
     */
    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }

    // ---------- Getters ----------

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCredits() {
        return credits;
    }

    // ---------- Setters (with validation) ----------

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name.trim();
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be empty");
        }
        this.id = id.trim();
    }

    public void setMajor(String major) {
        if (major == null || major.trim().isEmpty()) {
            throw new IllegalArgumentException("Major cannot be empty");
        }
        this.major = major.trim();
    }

    public void setGpa(double gpa) {
        if (gpa < MIN_GPA || gpa > MAX_GPA) {
            throw new IllegalArgumentException(
                    "GPA must be between " + MIN_GPA + " and " + MAX_GPA + ", got " + gpa);
        }
        this.gpa = gpa;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative, got " + credits);
        }
        this.credits = credits;
    }

    // ---------- Utility methods ----------

    /**
     * Increases the total number of earned credits.
     *
     * @param c number of credits to add (must be positive)
     */
    public void addCredits(int c) {
        if (c <= 0) {
            throw new IllegalArgumentException("Credits to add must be positive, got " + c);
        }
        this.credits += c;
    }

    /**
     * Sets a new GPA value (validated by the setter).
     */
    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    /**
     * @return true if the student's GPA is at least 3.5
     */
    public boolean isHonors() {
        return gpa >= HONORS_THRESHOLD;
    }

    @Override
    public String toString() {
        return String.format("Student{name='%s', id='%s', major='%s', gpa=%.2f, credits=%d, honors=%s}",
                name, id, major, gpa, credits, isHonors() ? "yes" : "no");
    }
}
