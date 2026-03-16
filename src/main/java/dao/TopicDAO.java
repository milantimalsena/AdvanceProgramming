package dao;   // DAO layer (Data Access Object)

import model.Topic;           // Importing POJO class
import utils.DBConnection;    // Importing database connection utility

import java.sql.*;            // Importing JDBC classes
import java.util.ArrayList;   // Used to store multiple Topic objects

/**
 * TopicDAO class provides implementation of TopicDAOInterface.
 *
 * This class contains actual database logic (JDBC code).
 * It connects Java application with database.
 */
public class TopicDAO implements TopicDAOInterface {


    /**
     * This method inserts a Topic into database.
     *
     * @param topic → Topic object received from application
     * @return true if insertion successful, otherwise false
     */
    @Override
    public boolean insertTopic(Topic topic) {

        // Basic validation: prevent null or empty topic name
        if (topic == null || topic.getName() == null || topic.getName().trim().isEmpty()) {
            return false;
        }

        // SQL query with parameter placeholder (?)
        // NOW() automatically inserts current date and time
        String sql = "INSERT INTO topic(name,created_at,updated_at) VALUES (?,NOW(),NOW())";

        // try-with-resources automatically closes connection and statement
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Setting value for ? placeholder
            ps.setString(1, topic.getName().trim());

            // executeUpdate() is used for INSERT, UPDATE, DELETE
            int rows = ps.executeUpdate();

            // If rows affected > 0, insertion successful
            return rows > 0;

        } catch (SQLException e) {

            // Print error message if something goes wrong
            System.out.println(e.getMessage());
            return false;
        }
    }


    /**
     * This method fetches all topics from database.
     *
     * @return ArrayList of Topic objects
     */
    @Override
    public ArrayList<Topic> fetchAllTopic() {

        // Creating empty list to store results
        ArrayList<Topic> topics = new ArrayList<>();

        // SQL query to fetch all records ordered by ID
        String sql = "SELECT id, name, created_at, updated_at FROM topic ORDER BY id";

        // try-with-resources ensures:
        // - Connection closed
        // - PreparedStatement closed
        // - ResultSet closed
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Loop through each row in result set
            while (rs.next()) {

                // Getting column values from database
                int id = rs.getInt("id");
                String name = rs.getString("name");
                Timestamp created = rs.getTimestamp("created_at");
                Timestamp updated = rs.getTimestamp("updated_at");

                // Converting Timestamp to LocalDateTime
                Topic topic = new Topic(
                        id,
                        name,
                        created != null ? created.toLocalDateTime() : null,
                        updated != null ? updated.toLocalDateTime() : null
                );

                // Adding object to list
                topics.add(topic);
            }

        } catch (SQLException e) {

            // Print error message
            System.out.println(e.getMessage());
        }

        // Returning list of topics
        return topics;
    }

}