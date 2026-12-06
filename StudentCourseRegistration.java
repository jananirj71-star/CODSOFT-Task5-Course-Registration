package Course;

import java.util.*;

// ---------------------- Course ----------------------
class Course {
    private final String code;
    private final String title;
    private final String description;
    private final int capacity;
    private final String schedule;
    private int enrolled;

    public Course(String code, String title, String description, int capacity, String schedule) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.capacity = capacity;
        this.schedule = schedule;
        this.enrolled = 0;
    }

    public String getCode() { return code; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getCapacity() { return capacity; }
    public String getSchedule() { return schedule; }
    public int getEnrolled() { return enrolled; }
    public int getAvailableSlots() { return capacity - enrolled; }
    public boolean isFull() { return enrolled >= capacity; }

    public boolean addStudent() {
        if (isFull()) return false;
        enrolled++;
        return true;
    }

    public void removeStudent() {
        if (enrolled > 0) enrolled--;
    }

    @Override
    public String toString() {
        return String.format("%-8s | %-24s | %-14s | Slots: %d/%d%n         %s",
                code, title, schedule, getAvailableSlots(), capacity, description);
    }
}

// ---------------------- Student ----------------------
class Student {
    private final String id;
    private final String name;
    private final List<Course> registeredCourses = new ArrayList<>();

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<Course> getRegisteredCourses() { return registeredCourses; }

    public boolean isRegisteredFor(Course course) {
        return registeredCourses.contains(course);
    }
}

// ---------------------- Registration System ----------------------
class RegistrationSystem {
    private final Map<String, Course> courseDb = new LinkedHashMap<>();
    private final Map<String, Student> studentDb = new LinkedHashMap<>();

    public void addCourse(Course c) {
        courseDb.put(c.getCode().toUpperCase(), c);
    }

    public Course findCourse(String code) {
        return courseDb.get(code.trim().toUpperCase());
    }

    public void addStudent(Student s) {
        studentDb.put(s.getId().toUpperCase(), s);
    }

    public Student findStudent(String id) {
        return studentDb.get(id.trim().toUpperCase());
    }

    public void listCourses() {
        System.out.println("\n================ AVAILABLE COURSES ================");
        for (Course c : courseDb.values()) {
            System.out.println(c);
            System.out.println("---------------------------------------------------");
        }
    }

    public void registerCourse(Student s, String code) {
        Course c = findCourse(code);
        if (c == null) {
            System.out.println("Course '" + code + "' does not exist.");
        } else if (s.isRegisteredFor(c)) {
            System.out.println("You are already registered for " + c.getCode() + ".");
        } else if (c.isFull()) {
            System.out.println("Sorry, " + c.getCode() + " is full. No slots available.");
        } else {
            c.addStudent();
            s.getRegisteredCourses().add(c);
            System.out.println("Successfully registered for " + c.getCode() + " - " + c.getTitle());
        }
    }

    public void dropCourse(Student s, String code) {
        Course c = findCourse(code);
        if (c == null || !s.isRegisteredFor(c)) {
            System.out.println("You are not registered for course '" + code + "'.");
        } else {
            s.getRegisteredCourses().remove(c);
            c.removeStudent();
            System.out.println("Dropped " + c.getCode() + " - " + c.getTitle());
        }
    }

    public void showStudentCourses(Student s) {
        System.out.println("\nStudent ID : " + s.getId());
        System.out.println("Name       : " + s.getName());
        if (s.getRegisteredCourses().isEmpty()) {
            System.out.println("Registered courses: none");
            return;
        }
        System.out.println("Registered courses:");
        for (Course c : s.getRegisteredCourses()) {
            System.out.printf("  - %s | %s | %s%n", c.getCode(), c.getTitle(), c.getSchedule());
        }
    }
}

// ---------------------- Main ----------------------
public class StudentCourseRegistration {

    public static void main(String[] args) {
        RegistrationSystem system = new RegistrationSystem();
        loadSampleData(system);

        Scanner sc = new Scanner(System.in);
        System.out.println("===== STUDENT COURSE REGISTRATION SYSTEM =====");

        Student student = null;
        while (student == null) {
            System.out.print("Enter your Student ID (e.g. S101): ");
            student = system.findStudent(sc.nextLine());
            if (student == null) System.out.println("Student not found. Try again.");
        }
        System.out.println("Welcome, " + student.getName() + "!");

        boolean running = true;
        while (running) {
            System.out.println("\n----------- MENU -----------");
            System.out.println("1. View available courses");
            System.out.println("2. Register for a course");
            System.out.println("3. Drop a course");
            System.out.println("4. View my registered courses");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    system.listCourses();
                    break;
                case "2":
                    System.out.print("Enter course code to register: ");
                    system.registerCourse(student, sc.nextLine());
                    break;
                case "3":
                    System.out.print("Enter course code to drop: ");
                    system.dropCourse(student, sc.nextLine());
                    break;
                case "4":
                    system.showStudentCourses(student);
                    break;
                case "5":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please enter 1-5.");
            }
        }
        sc.close();
    }

    private static void loadSampleData(RegistrationSystem system) {
        system.addCourse(new Course("CS101", "Intro to Programming", "Basics of Java programming.", 3, "Mon 9-10 AM"));
        system.addCourse(new Course("CS201", "Data Structures", "Arrays, lists, trees, graphs.", 2, "Tue 11-12 AM"));
        system.addCourse(new Course("CS301", "Database Systems", "SQL, normalization, transactions.", 30, "Wed 2-3 PM"));
        system.addCourse(new Course("MA101", "Discrete Mathematics", "Logic, sets, combinatorics.", 25, "Thu 10-11 AM"));
        system.addCourse(new Course("EN101", "Technical Writing", "Reports and documentation skills.", 20, "Fri 1-2 PM"));

        system.addStudent(new Student("S101", "Athula"));
        system.addStudent(new Student("S102", "Priya"));
        system.addStudent(new Student("S103", "Rahul"));
    }
}