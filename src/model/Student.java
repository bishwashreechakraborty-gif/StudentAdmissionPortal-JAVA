package model;

public class Student {
    private String studentId;
    private String name;
    private String email;
    private String phone;
    private String course;
    private int age;
    private String gender;
    private double percentage;
    private String status; // PENDING, APPROVED, REJECTED

    // Constructor
    public Student(String studentId, String name, String email, String phone,
                   String course, int age, String gender, double percentage) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.course = course;
        this.age = age;
        this.gender = gender;
        this.percentage = percentage;
        this.status = "PENDING";
    }

    // Getters
    public String getStudentId()  { return studentId; }
    public String getName()       { return name; }
    public String getEmail()      { return email; }
    public String getPhone()      { return phone; }
    public String getCourse()     { return course; }
    public int    getAge()        { return age; }
    public String getGender()     { return gender; }
    public double getPercentage() { return percentage; }
    public String getStatus()     { return status; }

    // Setters
    public void setStatus(String status) { this.status = status; }
    public void setName(String name)     { this.name = name; }
    public void setEmail(String email)   { this.email = email; }
    public void setPhone(String phone)   { this.phone = phone; }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %-20s | Course: %-15s | %%: %.1f | Status: %s",
                studentId, name, course, percentage, status);
    }
}