package assignment1;

import java.io.File;
import java.util.Scanner;

public class TA extends Person {
    private int totalHours;

    public TA(String firstName, String lastName) {
        super(firstName, lastName, "TA");
    }

    @Override
    public int getParticipatingHours(int courseHours) {
        // TA attends only lab hours
        if (courseHours > 4) {
            return 2;
        } else {
            return 1;
        }
    }

    public void addCourse(int courseHours) {
        totalHours += getParticipatingHours(courseHours);
    }

    @Override
    public int calculateTotalHours() {
        return totalHours;
    }

    public static TA[] loadTAs(String filePath) {
        TA[] tas = new TA[10]; // Initial size
        int count = 0;

        try {
            try (Scanner fileScanner = new Scanner(new File(filePath))) {
                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine();
                    if (line.equals("end")) {
                        break;
                    }
                    
                    String[] parts = line.split(" ");
                    if (parts[0].equals("TA")) {
                        String firstName = parts[1];
                        String lastName = parts[2];
                        int courseHours = Integer.parseInt(parts[4]);
                        
                        TA existingTA = findTA(tas, count, firstName, lastName);
                        if (existingTA == null) {
                            if (count >= tas.length) {
                                tas = expandTAArray(tas); // Expand array if needed
                            }
                            tas[count] = new TA(firstName, lastName);
                            tas[count].addCourse(courseHours);
                            count++;
                        } else {
                            existingTA.addCourse(courseHours);
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading TAs from file: " + e.getMessage());
        }

        TA[] result = new TA[count];
        System.arraycopy(tas, 0, result, 0, count); // make array to actual size
        return result;
    }

    private static TA findTA(TA[] tas, int count, String firstName, String lastName) {
        for (int i = 0; i < count; i++) {
            if (tas[i].firstName.equals(firstName) && tas[i].lastName.equals(lastName)) {
                return tas[i];
            }
        }
        return null;
    }

    private static TA[] expandTAArray(TA[] tas) {
        TA[] newArray = new TA[tas.length * 2];
        System.arraycopy(tas, 0, newArray, 0, tas.length);
        return newArray;
    }
}
