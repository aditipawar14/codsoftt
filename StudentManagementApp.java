import java.io.*;
import java.util.*;


class Student implements Serializable {
    private String name;
    private String rollNo;
    private String grade;

    public Student(String name, String rollNo, String grade) {
        this.name = name;
        this.rollNo = rollNo;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getGrade() {
        return grade;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Roll No: " + rollNo + ", Grade: " + grade;
    }
}



class StudentManagementSystem {

    private ArrayList<Student> students = new ArrayList<>();
    private final String fileName = "students.dat";

    public StudentManagementSystem() {
        loadFromFile();
    }

    
    public void addStudent(Student s) {
        students.add(s);
        saveToFile();
        System.out.println("Student added successfully!");
    }

    
    public void removeStudent(String rollNo) {
        Student s = searchStudent(rollNo);
        if (s != null) {
            students.remove(s);
            saveToFile();
            System.out.println("Student removed successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    
    public Student searchStudent(String rollNo) {
        for (Student s : students) {
            if (s.getRollNo().equalsIgnoreCase(rollNo)) {
                return s;
            }
        }
        return null;
    }

    
    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    
    public void editStudent(String rollNo, String newName, String newGrade) {
        Student s = searchStudent(rollNo);
        if (s != null) {
            s.setName(newName);
            s.setGrade(newGrade);
            saveToFile();
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    
    public void saveToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(students);
        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    
    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            students = (ArrayList<Student>) in.readObject();
        } catch (Exception e) {
            students = new ArrayList<>(); 
        }
    }
}




public class StudentManagementApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Edit Student");
            System.out.println("4. Search Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty!");
                        break;
                    }

                    System.out.print("Enter Roll No: ");
                    String roll = sc.nextLine();
                    if (roll.isEmpty()) {
                        System.out.println("Roll number cannot be empty!");
                        break;
                    }

                    System.out.print("Enter Grade: ");
                    String grade = sc.nextLine();
                    if (grade.isEmpty()) {
                        System.out.println("Grade cannot be empty!");
                        break;
                    }

                    sms.addStudent(new Student(name, roll, grade));
                    break;

                case 2:
                    System.out.print("Enter Roll No to remove: ");
                    String rRemove = sc.nextLine();
                    sms.removeStudent(rRemove);
                    break;

                case 3:
                    System.out.print("Enter Roll No to edit: ");
                    String rEdit = sc.nextLine();

                    System.out.print("Enter new Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new Grade: ");
                    String newGrade = sc.nextLine();

                    sms.editStudent(rEdit, newName, newGrade);
                    break;

                case 4:
                    System.out.print("Enter Roll No to search: ");
                    String rSearch = sc.nextLine();
                    Student found = sms.searchStudent(rSearch);

                    if (found != null)
                        System.out.println(found);
                    else
                        System.out.println("Student not found!");
                    break;

                case 5:
                    sms.displayAll();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }
}
