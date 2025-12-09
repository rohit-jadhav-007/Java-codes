import java.util.Scanner;

import java.util.ArrayList;

class StudentManagement {
    private ArrayList<Student> students = new ArrayList<>();

    // Add
    public void addStudent(Student student) {
        students.add(student);
    }

    // Get All
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    // Get By ID
    public Student getStudentById(int id) {
        for (int i = 0; i < students.size(); i++) {
        Student s = students.get(i);
        if (s.getId() == id) {
            return s;
        }
    }
        return null;
    }

    // Update
    public boolean updateStudent(int id, Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                students.set(i, updatedStudent);
                return true;
            }
        }
        return false;
    }

    // Delete
    public void deleteStudent(int id) {
    for (int i = 0; i < students.size(); i++) {
        Student s = students.get(i);
        if (s.getId() == id) {
            students.remove(i);
            break; // Use break to exit the loop once the student is deleted
        }
    }
}


    // Sort by Marks (Bubble Sort)
    public ArrayList<Student> sortByMarks() {
        for (int i = 0; i < students.size() - 1; i++) {
            for (int j = 0; j < students.size() - i - 1; j++) {
                if (students.get(j).getMarks() > students.get(j + 1).getMarks()) {
                    // swap
                    Student temp = students.get(j);
                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);
                }
            }
        }
        return students;
    }
}


 class Student {
    private int id;
    private String name;
    private int age;
    private int marks;

    public Student(int id, String name, int age, int marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public int getMarks() { return marks; }
    public void setMarks(int marks) { this.marks = marks; }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", marks=" + marks +
                '}';
    }
}

public class StudentMain {
    public static void main(String[] args) {
        StudentManagement sm = new StudentManagement();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Get Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort Students by Marks");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    //0
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();
                    sm.addStudent(new Student(id, name, age, marks));
                    break;

                case 2:
                    System.out.println(sm.getAllStudents());
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int searchId = sc.nextInt();
                    System.out.println(sm.getStudentById(searchId));
                    break;

                case 4:
                    System.out.print("Enter ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine(); // consume newline

                    // First check if student exists
                    Student existingStudent = sm.getStudentById(updateId);

                    if (existingStudent == null) {
                    System.out.println("❌ Student with ID " + updateId + " not found!");
                    } else {
                    // Only ask for details if student exists
                    System.out.print("Enter Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int newAge = sc.nextInt();
                    System.out.print("Enter Marks: ");
                    int newMarks = sc.nextInt();

                    boolean updated = sm.updateStudent(updateId, new Student(updateId, newName, newAge, newMarks));

                        if (updated) {
                            System.out.println("✅ Student updated successfully!");
                        }
                    }
                break;


                case 5:
                    System.out.print("Enter ID to delete: ");
                    int deleteId = sc.nextInt();
                    sm.deleteStudent(deleteId);
                    break;

                case 6:
                    System.out.println("Sorted by Marks: " + sm.sortByMarks());
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
