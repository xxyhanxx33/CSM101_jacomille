package CCPRGGL2;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;
import java.io.FileNotFoundException;

public class jacomille {
	// TWO ARRAYLISTS
    static ArrayList<String> studentNames = new ArrayList<>();
    static ArrayList<String> studentCourses = new ArrayList<>();

    static Scanner input = new Scanner(System.in);

    // FILE NAME
    static String fileName = "students.txt";

    public static void main(String[] args) {

        // Load existing records from file
        loadRecords();

        int choice;

        do {
            System.out.println("\n===== STUDENT RECORD SYSTEM =====");
            System.out.println("1. Add New Student");
            System.out.println("2. View Records");
            System.out.println("3. Search Student");
            System.out.println("4. Save Records");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    addNew();
                    break;

                case 2:
                    viewRecords();
                    break;

                case 3:
                    searchRecord();
                    break;

                case 4:
                    saveRecords();
                    break;

                case 5:
                    saveRecords();
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    // METHOD 1: ADD NEW STUDENT
    // Adds a new student name and course to the two ArrayLists.
    // Parameters: None
    public static void addNew() {

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter student course: ");
        String course = input.nextLine();

        studentNames.add(name);
        studentCourses.add(course);

        System.out.println("Student added successfully!");
    }

    // METHOD 2: VIEW RECORDS
    // Displays all student records stored in the ArrayLists.
    // Parameters: None
    public static void viewRecords() {

        if (studentNames.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        System.out.println("\n===== STUDENT RECORDS =====");

        for (int i = 0; i < studentNames.size(); i++) {

            System.out.println("Student #" + (i + 1));
            System.out.println("Name: " + studentNames.get(i));
            System.out.println("Course: " + studentCourses.get(i));
            System.out.println("----------------------");
        }
    }

    // METHOD 3: SEARCH RECORD
    // Searches for a student using their name.
    // Parameters: None
    public static void searchRecord() {

        System.out.print("Enter student name to search: ");
        String searchName = input.nextLine();

        boolean found = false;

        for (int i = 0; i < studentNames.size(); i++) {

            if (studentNames.get(i).equalsIgnoreCase(searchName)) {

                System.out.println("\nRecord Found!");
                System.out.println("Name: " + studentNames.get(i));
                System.out.println("Course: " + studentCourses.get(i));

                found = true;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    // METHOD 4: SAVE RECORDS
    // Saves all records from the ArrayLists into a text file.
    // Parameters: None
    public static void saveRecords() {

        try {
            PrintWriter writer = new PrintWriter(fileName);

            for (int i = 0; i < studentNames.size(); i++) {

                writer.println(
                    studentNames.get(i) + "|" +
                    studentCourses.get(i)
                );
            }

            writer.close();

            System.out.println("Records saved successfully!");

        } catch (FileNotFoundException e) {

            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // METHOD 5: LOAD RECORDS
    // Reads saved records from the text file and puts them
    // back into the two ArrayLists.
    // Parameters: None
    public static void loadRecords() {

        try {
            File file = new File(fileName);
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] data = line.split("\\|", 2);

                if (data.length == 2) {
                    studentNames.add(data[0]);
                    studentCourses.add(data[1]);
                }
            }

            reader.close();

        } catch (FileNotFoundException e) {

            System.out.println("No existing file found. Starting new.");
        }
    }
	

}
