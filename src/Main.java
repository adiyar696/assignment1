/**
 * Driver program for the Student Management System.
 * Demonstrates the Student and Course classes and array processing.
 */
public class Main {

    public static void main(String[] args) {
        printHeader("PART 1: Creating and modifying students");

        Student[] students = {
                new Student("Aruzhan Bekova", "S001", "Software Engineering"),
                new Student("Dias Nurlanov", "S002", "Computer Science"),
                new Student("Madina Serikova", "S003", "Cybersecurity"),
                new Student("Timur Akhmetov", "S004", "Big Data Analysis"),
                new Student("Alina Kim", "S005", "Media Technologies"),
                new Student("Yerlan Zhakupov", "S006", "IT Management")
        };

        System.out.println("Right after construction (gpa = 0.0, credits = 0):");
        System.out.println("  " + students[0]);

        double[] gpas = {3.85, 3.20, 3.55, 2.90, 3.95, 3.40};
        int[] credits = {60, 90, 45, 120, 75, 30};
        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
        }
        students[1].addCredits(15); // extra semester for Dias

        System.out.println("\nAfter updating GPA and credits:");
        for (Student s : students) {
            System.out.println("  " + s);
        }

        printHeader("PART 1: Course and composition");

        Course course = new Course("Object-Oriented Programming", "Aidynkyzy Aidana", 5);
        for (int i = 0; i < 5; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("Error handling demo:");
        course.addStudent(students[5], 7);   // index out of range
        course.addStudent(students[5], 2);   // seat already taken
        course.addStudent(null, 0);          // null student
        try {
            students[5].updateGPA(4.7);      // invalid GPA
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            students[5].addCredits(-10);     // invalid credits
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println();
        System.out.print(course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent());
        System.out.printf("Course average GPA: %.2f%n", course.courseAverageGPA());

        printHeader("PART 2: Student array processing");

        System.out.println("Top student (highest GPA): " + getTopStudent(students));
        System.out.println("Number of honors students (GPA >= 3.5): " + countHonors(students));
        System.out.println("Total credits earned: " + totalCredits(students));
    }

    /**
     * @return the student with the highest GPA, or null if the array is empty
     */
    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    /**
     * @return how many students have honors status
     */
    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    /**
     * @return sum of credits of all students
     */
    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }

    private static void printHeader(String title) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println(" " + title);
        System.out.println("==================================================");
    }
}
