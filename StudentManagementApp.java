import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private int id;
    private String name;
    private int age;
    private String course;

    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void display() {
        System.out.println("ID: " + id +
                ", Name: " + name +
                ", Age: " + age +
                ", Course: " + course);
    }
}

public class StudentManagementApp {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // CREATE
    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        students.add(new Student(id, name, age, course));
        System.out.println("Student added successfully!");
    }

    // READ
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n--- Student Records ---");
        for (Student s : students) {
            s.display();
        }
    }

    // UPDATE
    static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println();
                System.out.println();
                System.out.println("What You want to update");
                System.out.println("1. Student Name");
                System.out.println("2. Student Age");
                System.out.println("3. Student Course");
                System.out.println("4. All Details");
                System.out.print("Enter your choice: ");
                int u = sc.nextInt();
                sc.nextLine();

                if(u==1){
                    System.out.print("Enter new Name: ");
                    s.setName(sc.nextLine());
                }
                else if(u==2){
                    System.out.print("Enter new Age: ");
                    s.setAge(sc.nextInt());
                    sc.nextLine();
                }else if(u==3){
                    System.out.print("Enter new Course: ");
                    s.setCourse(sc.nextLine());
                }else{
                    System.out.print("Enter new Name: ");
                    s.setName(sc.nextLine());
                    System.out.print("Enter new Age: ");
                    s.setAge(sc.nextInt());
                    System.out.print("Enter new Course: ");
                    s.setCourse(sc.nextLine());
                }
                
                // sc.nextLine();

                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // DELETE (safe way)
    static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                students.remove(i);
                System.out.println("Student deleted successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }


    public static void main(String[] args) {

        while (true) {
            System.out.println("\n****** STUDENT MANAGEMENT SYSTEM ******");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = StudentManagementApp.sc.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> {
                    System.out.println("Exiting... Thank you!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}