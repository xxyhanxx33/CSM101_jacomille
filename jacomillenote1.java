package CCPRGGL2;

// IMPORTS
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class jacomillenote1 {

    // ==================================
    // GLOBAL VARIABLES
    // ==================================

    // Stores multiple fruit names.
    static ArrayList<String> fruits = new ArrayList<>();

    // Accepts user input.
    static Scanner scan = new Scanner(System.in);


    // ==================================
    // METHOD 1: WRITE FILE
    // ==================================

    // Saves a fruit into fruits.txt.
    // newFruit = parameter containing the fruit name.
    // void = does not return a value.

    static void writeFile(String newFruit) {

        try {

            // Creates a File object.
            File path = new File("fruits.txt");

            // Checks if the file exists.
            if (!path.exists()) {

                // Creates the file if it does not exist.
                path.createNewFile();
            }

            // FileWriter writes data into the file.
            // true = APPEND (keeps previous data).
            FileWriter filewriter = new FileWriter(path, true);

            // BufferedWriter writes text efficiently.
            BufferedWriter bufferedwriter =
                new BufferedWriter(filewriter);

            // Writes the fruit name into the file.
            bufferedwriter.write(newFruit);

            // Moves to the next line.
            bufferedwriter.newLine();

            // Closes the writer.
            bufferedwriter.close();

        } catch (IOException e) {

            // Handles file writing errors.
            System.out.println("Error saving file: " + e.getMessage());
        }
    }


    // ==================================
    // METHOD 2: READ FILE
    // ==================================

    // Reads and displays all saved fruits.

    static void readFile() {

        // File name.
        String fileName = "fruits.txt";

        // Checks if the file exists.
        File path = new File(fileName);

        if (!path.exists()) {

            System.out.println("No saved fruits yet.");
            return;
        }

        // BufferedReader reads the file line by line.
        // try-with-resources automatically closes the reader.

        try (BufferedReader reader =
            new BufferedReader(new FileReader(fileName))) {

            String line;

            // Reads each line until the end of the file.
            while ((line = reader.readLine()) != null) {

                // Displays the fruit.
                System.out.println(line);
            }

        } catch (IOException e) {

            // Handles reading errors.
            System.out.println("Error reading file: " + e.getMessage());
        }
    }


    // ==================================
    // MAIN METHOD
    // ==================================

    public static void main(String[] args) {

        // Repeats the menu until the user exits.
        while (true) {

            // Displays the menu.
            System.out.println("\n------OPTIONS------");
            System.out.println("1: Add new items");
            System.out.println("2: Save Items");
            System.out.println("3: View items");
            System.out.println("0: Quit");

            // Accepts user's choice.
            System.out.print("Enter choice: ");
            int choice = scan.nextInt();

            // Checks the selected option.
            switch (choice) {

                // ==================================
                // CASE 1: ADD NEW FRUIT
                // ==================================

                case 1: {

                    System.out.print("Enter new fruit: ");

                    // Gets fruit name from user.
                    String newfruit = scan.next();

                    // Adds fruit to ArrayList.
                    fruits.add(newfruit);

                    System.out.println("New fruit added!");

                    break;
                }


                // ==================================
                // CASE 2: SAVE FRUITS
                // ==================================

                case 2:

                    // Checks if ArrayList is empty.
                    if (fruits.isEmpty()) {

                        System.out.println("No new fruits to save.");

                    } else {

                        // Enhanced for loop.
                        // Goes through every fruit in ArrayList.

                        for (String newFruit : fruits) {

                            // Calls writeFile method.
                            writeFile(newFruit);
                        }

                        // Clears ArrayList after saving.
                        fruits.clear();

                        System.out.println("All fruits saved!");
                    }

                    break;


                // ==================================
                // CASE 3: VIEW SAVED FRUITS
                // ==================================

                case 3:

                    // Calls readFile method.
                    readFile();

                    break;


                // ==================================
                // CASE 0: EXIT PROGRAM
                // ==================================

                case 0:

                    System.out.println("Thank you!");

                    // Closes Scanner.
                    scan.close();

                    // Ends the main method.
                    return;


                // ==================================
                // DEFAULT: INVALID CHOICE
                // ==================================

                default:

                    System.out.println("Invalid choice!");

                    break;
            }
        }
    }
}