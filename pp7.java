
class Student {

    int id;
    String name;
    String program;

    Student(int id, String name, String program) {
        this.id = id;
        this.name = name;
        this.program = program;
    }

    void displayStudent() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Program: " + program);
    }
}

class Instructor {

    int id;
    String name;
    String department;
    String title;

    Instructor(int id, String name, String department, String title) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.title = title;
    }

    void displayInstructor() {
        System.out.println("Instructor ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Title: " + title);
    }
}

class Course {

    int id;
    String syllabus;
    String title;

    Course(int id, String syllabus, String title) {
        this.id = id;
        this.syllabus = syllabus;
        this.title = title;
    }

    void displayCourse() {
        System.out.println("Course ID: " + id);
        System.out.println("Syllabus: " + syllabus);
        System.out.println("Course Title: " + title);
    }
}

class CourseOffering {

    Student student;
    Instructor instructor;
    Course course;

    String time;
    int sectionNo;
    int roomId;
    int year;
    String semester;

    CourseOffering(Student student, Instructor instructor,
                   Course course, String time, int sectionNo,
                   int roomId, int year, String semester) {

        this.student = student;
        this.instructor = instructor;
        this.course = course;
        this.time = time;
        this.sectionNo = sectionNo;
        this.roomId = roomId;
        this.year = year;
        this.semester = semester;
    }

    void displayOffering() {

        System.out.println("Student ID: " + student.id);
        System.out.println("Instructor ID: " + instructor.id);
        System.out.println("Course ID: " + course.id);
        System.out.println("Time: " + time);
        System.out.println("Section No: " + sectionNo);
        System.out.println("Room ID: " + roomId);
        System.out.println("Year: " + year);
        System.out.println("Semester: " + semester);
    }
}

public class pp7{

    public static void main(String[] args) {

        Student s1 = new Student(101, "Rahim", "CSE");

        Instructor i1 = new Instructor(201, "Karim",
                "Computer Science", "Lecturer");

        Course c1 = new Course(301, "Java and OOP",
                "Object Oriented Programming");

        CourseOffering offering = new CourseOffering(
                s1, i1, c1, "10:00 AM",
                1, 405, 2026, "Spring"
        );

        System.out.println("===== STUDENT DETAILS =====");
        s1.displayStudent();

        System.out.println("\n===== INSTRUCTOR DETAILS =====");
        i1.displayInstructor();

        System.out.println("\n===== COURSE DETAILS =====");
        c1.displayCourse();

        System.out.println("\n===== COURSE OFFERING DETAILS =====");
        offering.displayOffering();
    }
}

