/**
 * Represents a course that contains an array of Student objects.
 * Course "has" students - this is composition (a has-a relationship).
 */
public class Course {

    private String courseName;
    private String instructor;
    private Student[] students;

    /**
     * Creates a course with a fixed number of seats.
     *
     * @param size maximum number of students (must be positive)
     */
    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor name cannot be empty");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive, got " + size);
        }
        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        this.students = new Student[size];
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public int getCapacity() {
        return students.length;
    }

    /**
     * Inserts a student into the given position of the array.
     *
     * @return true if the student was added, false if the index is invalid,
     *         the student is null or the seat is already taken
     */
    public boolean addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: cannot add a null student.");
            return false;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Error: index " + index + " is out of range (0-"
                    + (students.length - 1) + ").");
            return false;
        }
        if (students[index] != null) {
            System.out.println("Error: seat " + index + " is already taken by "
                    + students[index].getName() + ".");
            return false;
        }
        students[index] = s;
        return true;
    }

    /**
     * @return number of non-empty seats in the course
     */
    public int getEnrolledCount() {
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                count++;
            }
        }
        return count;
    }

    /**
     * Computes the average GPA of all enrolled students (empty seats are skipped).
     *
     * @return average GPA, or 0.0 if no students are enrolled
     */
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    /**
     * @return the student with the most credits, or null if the course is empty
     */
    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Course: %s | Instructor: %s | Enrolled: %d/%d | Average GPA: %.2f%n",
                courseName, instructor, getEnrolledCount(), students.length, courseAverageGPA()));
        for (int i = 0; i < students.length; i++) {
            sb.append(String.format("  [%d] %s%n", i,
                    students[i] == null ? "(empty)" : students[i].getName()));
        }
        return sb.toString();
    }
}
