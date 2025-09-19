package assignment1;

import java.io.File;
import java.util.Scanner;

public class Student extends Person {
    private int totalHours;

    public Student(String firstName, String lastName) {
        super(firstName, lastName, "Student");
    }

    @Override
    public int getParticipatingHours(int courseHours) {
        return courseHours; // Student attends all course hours
    }

    public void addCourse(int courseHours) {
        totalHours += getParticipatingHours(courseHours);
    }

    @Override
    public int calculateTotalHours() {
        return totalHours;
    }

    public static Student[] loadStudents(String filePath) {
        Student[] students = new Student[10]; // Initial size
        int count = 0;

        try {
            try (Scanner fileScanner = new Scanner(new File(filePath))) {
                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine();
                    if (line.equals("end")) {
                        break;
                    }
                    
                    String[] parts = line.split(" ");
                    if (parts[0].equals("Student")) {
                        String firstName = parts[1];
                        String lastName = parts[2];
                        int courseHours = Integer.parseInt(parts[4]);
                        
                        Student existingStudent = findStudent(students, count, firstName, lastName);
                        if (existingStudent == null) {
                            if (count >= students.length) {
                                students = expandStudentArray(students); // Expand array if needed
                            }
                            students[count] = new Student(firstName, lastName);
                            students[count].addCourse(courseHours);
                            count++;
                        } else {
                            existingStudent.addCourse(courseHours);
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading students from file: " + e.getMessage());
        }

        Student[] result = new Student[count];
        System.arraycopy(students, 0, result, 0, count); // make array to actual size
        return result;
    }

    private static Student findStudent(Student[] students, int count, String firstName, String lastName) {
        for (int i = 0; i < count; i++) {
            if (students[i].firstName.equals(firstName) && students[i].lastName.equals(lastName)) {
                return students[i];
            }
        }
        return null;
    }

    private static Student[] expandStudentArray(Student[] students) {
        Student[] newArray = new Student[students.length * 2];
        System.arraycopy(students, 0, newArray, 0, students.length);
        return newArray;
    }
}
