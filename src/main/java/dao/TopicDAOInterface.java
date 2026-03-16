package dao;   // This interface belongs to the 'dao' package (Data Access Object layer)

import model.Topic;   // Importing Topic class (POJO)

import java.util.ArrayList;  // Used to store multiple Topic objects

/**
 * TopicDAOInterface defines database operations related to Topic.
 * DAO = Data Access Object
 * It acts as a bridge between:
 *   Java Application  ↔  Database
 * This is an interface, so:
 * - It only declares methods
 * - It does NOT provide implementation
 * - Implementation will be done in another class
 *   (e.g., TopicDAO or TopicController)
 */
public interface TopicDAOInterface {

    /**
     * This method is used to insert a Topic into database.
     *
     * @param topic → Topic object containing data to insert
     * @return true  → if insertion successful
     *         false → if insertion failed
     */
    boolean insertTopic(Topic topic);


    /**
     * This method fetches all Topic records from database.
     *
     * @return ArrayList of Topic objects
     *         Each object represents one row from database table.
     */
    ArrayList<Topic> fetchAllTopic();

}