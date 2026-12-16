# Assignment 1: Object-Oriented Student Management System

**Course:** Object-Oriented Programming
**Language:** Java 17+ (tested on OpenJDK 21)

---

## A. Project Overview

This project is a small console application that manages university students and courses.
It is built around two model classes and one driver program:

| Class | Purpose |
|-------|---------|
| `Student` | Stores one student's name, ID, major, GPA and earned credits. Provides validated getters/setters and helper methods (`addCredits`, `updateGPA`, `isHonors`). |
| `Course` | Represents a course taught by an instructor. It holds an **array of `Student` objects** and calculates the average GPA and the student with the most credits. |
| `Main` | Driver program. Creates students, changes their GPA and credits, fills a course, demonstrates error handling and runs array processing (`getTopStudent`, `countHonors`, `totalCredits`). |

**Goal of the program:** show how real-world entities (students, courses) can be modelled with classes and objects,
and how data stays consistent when it is hidden behind methods.

### How the project integrates the learned topics

| Topic | Where it is used |
|-------|------------------|
| Data types & variables | `String`, `double`, `int`, `boolean` fields and local variables |
| Conditions | Validation in setters, `isHonors()`, index checks in `addStudent()` |
| Loops | `for` / for-each loops in `courseAverageGPA()`, `highestCreditStudent()`, `getTopStudent()`, `countHonors()`, `totalCredits()` |
| Arrays | `Student[] students` inside `Course`, `Student[]`, `double[]`, `int[]` in `Main` |
| Classes, objects, constructors | `Student`, `Course` with constructors that set the initial state |
| Encapsulation & data hiding | All fields are `private`; access only through public getters/setters |
| Abstraction | `Course` hides how GPA average or top student is computed - callers just call a method |
| Composition | `Course` *has* `Student` objects (has-a relationship) |
| Error handling | `IllegalArgumentException` for invalid data, safe checks for wrong array indexes and `null` |

---

## B. Class Descriptions

### `Student`

**Fields (all `private`):**

| Field | Type | Meaning |
|-------|------|---------|
| `name` | `String` | Full name |
| `id` | `String` | Student ID |
| `major` | `String` | Academic program |
| `gpa` | `double` | Current GPA (0.0 - 4.0) |
| `credits` | `int` | Total earned credits (≥ 0) |

**Constructor:** `Student(String name, String id, String major)` - sets name, ID and major
(through the setters, so they are validated) and initializes `gpa = 0.0`, `credits = 0`.

**Methods:**

| Method | Description |
|--------|-------------|
| `getName()`, `getId()`, `getMajor()`, `getGpa()`, `getCredits()` | Return field values |
| `setName()`, `setId()`, `setMajor()` | Reject `null` / empty strings |
| `setGpa(double)` | Accepts only values from 0.0 to 4.0 |
| `setCredits(int)` | Rejects negative values |
| `addCredits(int c)` | Increases credits by `c` (`c` must be positive) |
| `updateGPA(double newGPA)` | Sets a new GPA (uses `setGpa`, so it is validated) |
| `isHonors()` | Returns `true` if GPA ≥ 3.5 |
| `toString()` | Returns e.g. `Student{name='Alina Kim', id='S005', major='Media Technologies', gpa=3.95, credits=75, honors=yes}` |

Invalid data throws an `IllegalArgumentException` with a clear message, so an object can never get into an invalid state.

### `Course`

**Fields (all `private`):** `courseName`, `instructor`, `Student[] students`.

**Constructor:** `Course(String courseName, String instructor, int size)` - creates an empty array of `size` seats
(size must be positive).

**Methods:**

| Method | Description |
|--------|-------------|
| `addStudent(Student s, int index)` | Puts the student into seat `index`. Returns `false` and prints an error if the index is out of range, the seat is already taken, or the student is `null` |
| `courseAverageGPA()` | Average GPA of enrolled students (empty seats skipped, returns 0.0 for an empty course) |
| `highestCreditStudent()` | Student with the maximum number of credits (`null` if empty) |
| `getEnrolledCount()`, `getCapacity()` | Number of filled seats / array size |
| `toString()` | Course summary: name, instructor, enrolled count, average GPA and the list of seats |

**Composition relationship:** a `Course` is built *from* `Student` objects - it stores them in its private array and
works with them only through their public methods (`getGpa()`, `getCredits()`, `getName()`).
`Course` never touches `Student`'s private fields directly. This is a **has-a** relationship:
*a course has students*.

### `Main` (driver)

1. Creates an array of 6 `Student` objects.
2. Updates their GPA and credits and prints them with `toString()`.
3. Creates a `Course` with 5 seats and inserts 5 students.
4. Demonstrates error handling (wrong index, occupied seat, `null` student, invalid GPA, negative credits).
5. Prints the course summary, the highest-credit student and the average GPA.
6. Runs the static array-processing methods:
   - `Student getTopStudent(Student[] arr)` - highest GPA
   - `int countHonors(Student[] arr)` - number of honors students
   - `int totalCredits(Student[] arr)` - sum of all credits

A UML class diagram is in [`docs/uml-diagram.md`](docs/uml-diagram.md).

---

## C. Instructions to Compile and Run

Requirements: JDK 17 or newer.

```bash
git clone <repository-url>
cd assignment1-student-management/src
javac *.java
java Main
```

Or in IntelliJ IDEA: open the project, mark `src` as *Sources Root* and run `Main.main()`.

---

## D. Screenshots

### Program output

![Program output](docs/screenshots/program_output.png)

What the screenshot shows:

- **Part 1:** students right after construction (GPA 0.0, credits 0) and after `updateGPA()` / `addCredits()`.
- **Error handling:** index out of range, seat already taken, `null` student, GPA 4.7 and negative credits are all rejected.
- **Course:** summary via `toString()`, highest-credit student (Timur Akhmetov, 120 credits) and average GPA **3.49**.
- **Part 2:** top student by GPA (Alina Kim, 3.95), **3** honors students, **435** total credits.

---

## E. Reflection

While working on this assignment I learned how to turn a written specification into Java classes and how
encapsulation works in practice. Making every field `private` and putting validation into the setters means that a
`Student` can never have a GPA of 4.7 or negative credits - the object protects its own state. I also practised
composition: the `Course` class does not copy student data, it stores references to `Student` objects and asks them
for information through getters. Writing the array-processing methods (`getTopStudent`, `countHonors`,
`totalCredits`) reinforced loops, conditions and working with arrays of objects.

The main challenges were handling edge cases: empty seats (`null`) in the course array, indexes outside the array
bounds, and an empty course when calculating the average (division by zero). I solved them with explicit checks
and by choosing clear return values (`false`, `null`, `0.0`). The benefits of OOP became obvious: each class has one
responsibility, the code is easier to read and test, and if the rules change (for example, the honors threshold) the
change is made in one place without breaking other code.

---

## Repository Structure

```
assignment1-student-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   ├── screenshots/
│   │   └── program_output.png
│   └── uml-diagram.md
├── README.md
└── .gitignore
```
