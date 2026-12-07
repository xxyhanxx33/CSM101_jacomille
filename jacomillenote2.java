
package CCPRGGL2;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;
import java.io.*;

public class jacomillenote2 {

    // ==================================
    // GLOBAL VARIABLES
    // ==================================

    static ArrayList<String> fruits = new ArrayList<>();
    static Scanner scan = new Scanner(System.in);

    // ==================================
    // METHOD 1: ADD
    // ==================================

    static void addFruit(String fruit) {
        fruits.add(fruit);
        System.out.println("Fruit added!");
    }

    // ==================================
    // METHOD 2: DISPLAY
    // ==================================

    static void displayFruits() {

        if (fruits.isEmpty()) {
            System.out.println("No fruits available.");
        } else {
            for (String fruit : fruits) {
                System.out.println(fruit);
            }
        }
    }

    // ==================================
    // METHOD 3: SEARCH
    // ==================================

    static int searchFruit(String fruit) {

        for (int i = 0; i < fruits.size(); i++) {

            if (fruits.get(i).equalsIgnoreCase(fruit)) {
                return i;
            }
        }

        return -1;
    }

    // ==================================
    // METHOD 4: UPDATE
    // ==================================

    static void updateFruit(int index, String newFruit) {

        if (index >= 0 && index < fruits.size()) {
            fruits.set(index, newFruit);
            System.out.println("Fruit updated!");
        } else {
            System.out.println("Invalid index.");
        }
    }

    // ==================================
    // METHOD 5: DELETE
    // ==================================

    static void deleteFruit(int index) {

        if (index >= 0 && index < fruits.size()) {
            fruits.remove(index);
            System.out.println("Fruit deleted!");
        } else {
            System.out.println("Invalid index.");
        }
    }

    // ==================================
    // METHOD 6: COUNT
    // ==================================

    static int countFruits() {
        return fruits.size();
    }

    // ==================================
    // METHOD 7: SORT
    // ==================================

    static void sortFruits() {
        Collections.sort(fruits);
        System.out.println("Fruits sorted!");
    }

    // ==================================
    // METHOD 8: REVERSE
    // ==================================

    static void reverseFruits() {
        Collections.reverse(fruits);
        System.out.println("Fruits reversed!");
    }

    // ==================================
    // METHOD 9: CHECK
    // ==================================

    static boolean checkFruit(String fruit) {
        return fruits.contains(fruit);
    }

    // ==================================
    // METHOD 10: CLEAR
    // ==================================

    static void clearFruits() {
        fruits.clear();
        System.out.println("All fruits removed!");
    }

    // ==================================
    // METHOD 11: WRITE FILE
    // ==================================

    static void writeFile() {

        try (BufferedWriter bw =
             new BufferedWriter(new FileWriter("fruits.txt", true))) {

            for (String fruit : fruits) {
                bw.write(fruit);
                bw.newLine();
            }

            fruits.clear();
            System.out.println("Saved successfully!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================================
    // METHOD 12: READ FILE
    // ==================================

    static void readFile() {

        try (BufferedReader br =
             new BufferedReader(new FileReader("fruits.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================================
    // METHOD 13: FACTORIAL
    // ==================================

    static int factorial(int n) {

        if (n <= 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    // ==================================
    // METHOD 14: AVERAGE
    // ==================================

    static double average(double a, double b, double c) {
        return (a + b + c) / 3;
    }

    // ==================================
    // METHOD 15: EVEN OR ODD
    // ==================================

    static void evenOdd(int number) {

        if (number % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }

    // ==================================
    // MAIN METHOD
    // ==================================

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== FRUIT SYSTEM =====");
            System.out.println("1. Add Fruit");
            System.out.println("2. Display Fruits");
            System.out.println("3. Search Fruit");
            System.out.println("4. Update Fruit");
            System.out.println("5. Delete Fruit");
            System.out.println("6. Count Fruits");
            System.out.println("7. Sort Fruits");
            System.out.println("8. Reverse Fruits");
            System.out.println("9. Check Fruit");
            System.out.println("10. Clear Fruits");
            System.out.println("11. Save Fruits");
            System.out.println("12. Read File");
            System.out.println("13. Factorial");
            System.out.println("14. Even or Odd");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            int choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter fruit: ");
                    addFruit(scan.nextLine());
                    break;

                case 2:
                    displayFruits();
                    break;

                case 3:
                    System.out.print("Search fruit: ");
                    int result = searchFruit(scan.nextLine());

                    if (result != -1) {
                        System.out.println("Found at index: " + result);
                    } else {
                        System.out.println("Not found.");
                    }
                    break;

                case 4:
                    displayFruits();
                    System.out.print("Enter index: ");
                    int index = scan.nextInt();
                    scan.nextLine();

                    System.out.print("Enter new fruit: ");
                    updateFruit(index, scan.nextLine());
                    break;

                case 5:
                    displayFruits();
                    System.out.print("Enter index: ");
                    deleteFruit(scan.nextInt());
                    scan.nextLine();
                    break;

                case 6:
                    System.out.println("Total: " + countFruits());
                    break;

                case 7:
                    sortFruits();
                    displayFruits();
                    break;

                case 8:
                    reverseFruits();
                    displayFruits();
                    break;

                case 9:
                    System.out.print("Enter fruit: ");
                    System.out.println(checkFruit(scan.nextLine()));
                    break;

                case 10:
                    clearFruits();
                    break;

                case 11:
                    if (fruits.isEmpty()) {
                        System.out.println("Nothing to save.");
                    } else {
                        writeFile();
                    }
                    break;

                case 12:
                    readFile();
                    break;

                case 13:
                    System.out.print("Enter number: ");
                    int n = scan.nextInt();

                    if (n >= 0 && n <= 12) {
                        System.out.println("Factorial: " + factorial(n));
                    } else {
                        System.out.println("Enter 0 to 12 only.");
                    }
                    break;

                case 14:
                    System.out.print("Enter number: ");
                    evenOdd(scan.nextInt());
                    break;

                case 0:
                    System.out.println("Thank you!");
                    scan.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
