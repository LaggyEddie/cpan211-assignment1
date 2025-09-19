package assignment1;

public class Tester {
    public static void main(String[] args) {
        String filePath = "records.txt"; // File containing the data

        // Load professors, TAs, and students from the file
        Professor[] professors = Professor.loadProfessors(filePath);
        TA[] tas = TA.loadTAs(filePath);
        Student[] students = Student.loadStudents(filePath);

        // Print total hours for professors
        for (Professor professor : professors) {
            System.out.println(professor);
        }

        // Print total hours for TAs
        for (TA ta : tas) {
            System.out.println(ta);
        }

        // Print total hours for students
        for (Student student : students) {
            System.out.println(student);
        }
    }
}
