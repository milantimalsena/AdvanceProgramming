package model;  // This class belongs to the 'model' package

// Importing LocalDateTime class to store date and time information
import java.time.LocalDateTime;

/**
 * Topic class represents a Topic entity (like a table in database).
 * This is a POJO (Plain Old Java Object) because:
 * - It has private variables (fields)
 * - It has public getters and setters
 * - It has constructors
 * - It does not contain business logic
 */
public class Topic {

    // Unique ID of the topic (usually primary key in database)
    private int id;

    // Name of the topic
    private String name;

    // Date and time when the topic was created
    private LocalDateTime createdAt;

    // Date and time when the topic was last updated
    private LocalDateTime updatedAt;


    // =========================
    // Getter and Setter Methods
    // =========================

    // Getter method to get the topic ID
    public int getId() {
        return id;
    }

    // Setter method to set the topic ID
    public void setId(int id) {
        this.id = id;
    }

    // Getter method to get the topic name
    public String getName() {
        return name;
    }

    // Setter method to set the topic name
    public void setName(String name) {
        this.name = name;
    }

    // Getter method to get created date and time
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Setter method to set created date and time
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    // Getter method to get updated date and time
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    // Setter method to set updated date and time
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }


    // =========================
    // Constructors
    // =========================

    /**
     * Constructor used when creating a new Topic
     * Example: new Topic("Java");
     * ID and dates are set later (by database)
     */
    public Topic(String name) {
        this.name = name;
    }

    /**
     * Constructor used when fetching data from database
     * All fields are initialized at once
     */
    public Topic(int id, String name, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }


    // =========================
    // toString() Method
    // =========================

    /**
     * This method is automatically called when we print the object.
     * Example: System.out.println(topic);
     * It returns a string representation of the object.
     */
    @Override
    public String toString() {
        return id + " " + name + " " + createdAt;
    }
}