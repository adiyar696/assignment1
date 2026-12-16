# UML Class Diagram

```mermaid
classDiagram
    class Student {
        -String name
        -String id
        -String major
        -double gpa
        -int credits
        +Student(String name, String id, String major)
        +getName() String
        +getId() String
        +getMajor() String
        +getGpa() double
        +getCredits() int
        +setName(String name) void
        +setId(String id) void
        +setMajor(String major) void
        +setGpa(double gpa) void
        +setCredits(int credits) void
        +addCredits(int c) void
        +updateGPA(double newGPA) void
        +isHonors() boolean
        +toString() String
    }
    class Course {
        -String courseName
        -String instructor
        -Student[] students
        +Course(String courseName, String instructor, int size)
        +getCourseName() String
        +getInstructor() String
        +getCapacity() int
        +getEnrolledCount() int
        +addStudent(Student s, int index) boolean
        +courseAverageGPA() double
        +highestCreditStudent() Student
        +toString() String
    }
    class Main {
        +main(String[] args)$ void
        +getTopStudent(Student[] arr)$ Student
        +countHonors(Student[] arr)$ int
        +totalCredits(Student[] arr)$ int
    }
    Course o-- "0..*" Student : contains
    Main ..> Course : uses
    Main ..> Student : uses
```
