package assignment1;

import java.io.File;
import java.util.Scanner;

public class Professor extends Person {
    private int totalHours;

    public Professor(String firstName, String lastName) {
        super(firstName, lastName, "Professor");
    }

    @Override

    public int getParticipatingHours(int courseHours) {
        int labHours;
        if (courseHours > 4) {
            labHours = 2;
        } else {
            labHours = 1;
        }
        return courseHours - labHours; // Professor attends only lecture hours
    }

    public void addCourse(int courseHours) {
        totalHours += getParticipatingHours(courseHours);
    }

    @Override
    public int calculateTotalHours() {
        return totalHours;
    }

    public static Professor[] loadProfessors(String filePath) {
        Professor[] professors = new Professor[10]; // Initial size
        int count = 0;

        try {
            try (Scanner fileScanner = new Scanner(new File(filePath))) {
                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine();
                    if (line.equals("end")) {
                        break;
                    }
                    
                    String[] parts = line.split(" ");
                    if (parts[0].equals("Professor")) {
                        String firstName = parts[1];
                        String lastName = parts[2];
                        int courseHours = Integer.parseInt(parts[4]);
                        
                        Professor existingProfessor = findProfessor(professors, count, firstName, lastName);
                        if (existingProfessor == null) {
                            if (count >= professors.length) {
                                professors = expandProfessorArray(professors); // Expand array if needed
                            }
                            professors[count] = new Professor(firstName, lastName);
                            professors[count].addCourse(courseHours);
                            count++;
                        } else {
                            existingProfessor.addCourse(courseHours);
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading professors from file: " + e.getMessage());
        }

        Professor[] result = new Professor[count];
        System.arraycopy(professors, 0, result, 0, count); // make array to actual size
        return result;
    }

    private static Professor findProfessor(Professor[] professors, int count, String firstName, String lastName) {
        for (int i = 0; i < count; i++) {
            if (professors[i].firstName.equals(firstName) && professors[i].lastName.equals(lastName)) {
                return professors[i];
            }
        }
        return null;
    }

    private static Professor[] expandProfessorArray(Professor[] professors) {
        Professor[] newArray = new Professor[professors.length * 2];
        System.arraycopy(professors, 0, newArray, 0, professors.length);
        return newArray;
    }
}
