package util;

import model.Student;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    private static final String FILE_PATH = "../data/students.txt";

    // Save all students to file
    public static void saveStudents(List<Student> students) {
        try {
            File file = new File(FILE_PATH);
            file.getParentFile().mkdirs(); // create data/ folder if not exists

            BufferedWriter writer = new BufferedWriter(new FileWriter(file));
            for (Student s : students) {
                // Format: id,name,email,phone,course,age,gender,percentage,status
                writer.write(s.getStudentId() + "," +
                             s.getName()      + "," +
                             s.getEmail()     + "," +
                             s.getPhone()     + "," +
                             s.getCourse()    + "," +
                             s.getAge()       + "," +
                             s.getGender()    + "," +
                             s.getPercentage()+ "," +
                             s.getStatus());
                writer.newLine();
            }
            writer.close();
            System.out.println("  [✓] Data saved to data/students.txt");

        } catch (IOException e) {
            System.out.println("  [!] Error saving data: " + e.getMessage());
        }
    }

    // Load students from file on startup
    public static List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return students; // no file yet, return empty list
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                if (parts.length < 9) continue; // skip bad lines

                String id         = parts[0];
                String name       = parts[1];
                String email      = parts[2];
                String phone      = parts[3];
                String course     = parts[4];
                int    age        = Integer.parseInt(parts[5]);
                String gender     = parts[6];
                double percentage = Double.parseDouble(parts[7]);
                String status     = parts[8];

                Student s = new Student(id, name, email, phone, course, age, gender, percentage);
                s.setStatus(status);
                students.add(s);
            }
            reader.close();
            System.out.println("  [✓] Loaded " + students.size() + " student(s) from file.");

        } catch (IOException e) {
            System.out.println("  [!] Error loading data: " + e.getMessage());
        }

        return students;
    }
}
