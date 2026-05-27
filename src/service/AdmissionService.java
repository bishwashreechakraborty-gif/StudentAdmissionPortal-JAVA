package service;

import model.Student;
import util.FileHandler;
import util.IdGenerator;
import util.Validator;

import java.util.ArrayList;
import java.util.List;

public class AdmissionService {

    private List<Student> students;

    // Constructor — loads saved data from file automatically
    public AdmissionService() {
        students = FileHandler.loadStudents();
    }

    // Save all students to file
    public void saveData() {
        FileHandler.saveStudents(students);
    }

    // Register a new student
    public String registerStudent(String name, String email, String phone,
                                   String course, int age, String gender, double percentage) {
        if (!Validator.isValidName(name))
            return "ERROR: Invalid name. Use letters only.";
        if (!Validator.isValidEmail(email))
            return "ERROR: Invalid email format.";
        if (!Validator.isValidPhone(phone))
            return "ERROR: Invalid phone. Must be 10-digit Indian number.";
        if (!Validator.isValidAge(age))
            return "ERROR: Age must be between 15 and 35.";
        if (!Validator.isValidPercentage(percentage))
            return "ERROR: Percentage must be between 0 and 100.";
        if (isEmailAlreadyRegistered(email))
            return "ERROR: Email already registered.";

        String id = IdGenerator.generateId();
        Student student = new Student(id, name, email, phone, course, age, gender, percentage);
        students.add(student);
        FileHandler.saveStudents(students); // auto-save after every registration
        return "SUCCESS: Student registered! Your ID is " + id;
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student findById(String id) {
        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    public List<Student> searchByName(String name) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(s);
            }
        }
        return result;
    }

    public String updateStatus(String id, String status) {
        Student s = findById(id);
        if (s == null) return "ERROR: Student not found.";
        s.setStatus(status.toUpperCase());
        FileHandler.saveStudents(students); // auto-save after update
        return "SUCCESS: Status updated to " + status.toUpperCase();
    }

    public String deleteStudent(String id) {
        Student s = findById(id);
        if (s == null) return "ERROR: Student not found.";
        students.remove(s);
        FileHandler.saveStudents(students); // auto-save after delete
        return "SUCCESS: Student record deleted.";
    }

    public int getTotalCount()    { return students.size(); }
    public int getApprovedCount() { return countByStatus("APPROVED"); }
    public int getPendingCount()  { return countByStatus("PENDING"); }
    public int getRejectedCount() { return countByStatus("REJECTED"); }

    private int countByStatus(String status) {
        int count = 0;
        for (Student s : students) {
            if (s.getStatus().equalsIgnoreCase(status)) count++;
        }
        return count;
    }

    private boolean isEmailAlreadyRegistered(String email) {
        for (Student s : students) {
            if (s.getEmail().equalsIgnoreCase(email)) return true;
        }
        return false;
    }
}
