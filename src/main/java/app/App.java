package app;   // Main application package

import dao.EntryDAO;
import dao.TopicDAO;       // Import DAO class
import model.Entry;
import model.Topic;        // Import POJO class

import java.util.ArrayList;
import java.util.Scanner;

/**
 * App class contains the main() method.
 * This is the starting point of the Java application.
 *
 * This class acts like Controller in simple architecture.
 * It interacts with user and calls DAO methods.
 */
public class App {

    public static void main(String[] args) {

        // Scanner object to take input from user (keyboard)
        Scanner scanner = new Scanner(System.in);

        // Creating DAO object to perform database operations
        TopicDAO topicDAO = new TopicDAO();
        EntryDAO entryDAO = new EntryDAO();

        // Infinite loop to keep program running until user exits
        while (true) {

            // Display menu options
            System.out.println("\n=== Learning Logs (Topics) ===");
            System.out.println("\n1. Add Topic");
            System.out.println("\n2. View Topics");
            System.out.println("\n3. Add Entry");
            System.out.println("\n4. View Entries");
            System.out.println("\n5. View Entries by Topic");
            System.out.println("\n6. Exit");
            System.out.print("\nChoose: ");

            // Taking user choice
            int choice = scanner.nextInt();

            // Consume leftover newline character
            scanner.nextLine();

            // Option 1: Add Topic
            if (choice == 1) {

                System.out.println("Enter Topic name: ");
                String name = scanner.nextLine();

                // Check if user entered empty topic
                if (name.trim().isEmpty()) {
                    System.out.println("Cannot add empty topic name");
                } else {

                    // Create Topic object and send to DAO
                    boolean ok = topicDAO.insertTopic(new Topic(name));

                    // Show success/failure message
                    System.out.println(ok ? "Topic Created" : "Not created");
                }

            }
            // Option 2: View Topics
            else if (choice == 2) {

                // Fetch all topics from database
                ArrayList<Topic> topics = topicDAO.fetchAllTopic();

                if (topics.isEmpty()) {
                    System.out.println("No topic found");
                } else {

                    // Loop through list and print each topic
                    for (Topic t : topics) {
                        System.out.println(t);
                    }
                }

            }
            // Option 3: Add Entry
            else if (choice == 3) {

                System.out.print("Enter Topic ID: ");
                int topicId = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter entry: ");
                String content = scanner.nextLine();

                boolean ok = entryDAO.insertEntry(new Entry(topicId, content));

                System.out.println(ok ? "Entry added" : "Entry not added");
            }
            // Option 4: View all entry
            else if (choice == 4) {

                ArrayList<Entry> entries = entryDAO.fetchAllEntries();

                if (entries.isEmpty()) {
                    System.out.println("No entries available");
                } else {
                    for (Entry e : entries) {
                        System.out.println(e);
                    }
                }
            }
            // Option 5: Bonus: View Entries by Topic
            else if (choice == 5) {

                System.out.print("Enter Topic ID: ");
                int topicId = scanner.nextInt();

                ArrayList<Entry> entries = entryDAO.fetchEntriesByTopic(topicId);

                if (entries.isEmpty()) {
                    System.out.println("No entries found for this topic");
                } else {
                    for (Entry e : entries) {
                        System.out.println(e);
                    }
                }
            }
            // Option 6: Exit Program
            else if (choice == 6) {

                System.out.println("Exiting program...");
                System.exit(0);  // Terminates program

            }
            // Invalid choice
            else {
                System.out.println("Wrong choice!! Please choose 1, 2 or 3");
            }
        }
    }
}