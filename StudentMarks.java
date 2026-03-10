import java.io.*;
import java.util.*;

class Student {
    String name;
    int totalMarks;

    Student(String name, int m1, int m2, int m3) {
        this.name = name;
        this.totalMarks = m1 + m2 + m3;
    }
}

public class StudentMarks {
    public static void main(String[] args) {
        String fileName = "students.txt";
        List<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String name = parts[0];
                    int m1 = Integer.parseInt(parts[1]);
                    int m2 = Integer.parseInt(parts[2]);
                    int m3 = Integer.parseInt(parts[3]);
                    students.add(new Student(name, m1, m2, m3));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }

        // Display results
        for (Student s : students) {
            System.out.println("Name: " + s.name + ", Total Marks: " + s.totalMarks);
        }
    }
}
