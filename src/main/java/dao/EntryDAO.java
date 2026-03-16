package dao;

import model.Entry;
import utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;

public class EntryDAO implements EntryDAOInterface {

    @Override
    public boolean insertEntry(Entry entry) {

        if (entry == null || entry.getContent() == null || entry.getContent().trim().isEmpty()) {
            return false;
        }

        String sql = "INSERT INTO entry(topic_id,content,created_at,updated_at) VALUES (?, ?, NOW(), NOW())";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, entry.getTopicId());
            ps.setString(2, entry.getContent());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public ArrayList<Entry> fetchAllEntries() {

        ArrayList<Entry> entries = new ArrayList<>();

        String sql = "SELECT * FROM entry";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Entry entry = new Entry(
                        rs.getInt("id"),
                        rs.getInt("topic_id"),
                        rs.getString("content"),
                        rs.getTimestamp("created_at").toLocalDateTime(),
                        rs.getTimestamp("updated_at").toLocalDateTime()
                );

                entries.add(entry);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return entries;
    }

    @Override
    public ArrayList<Entry> fetchEntriesByTopic(int topicId) {

        ArrayList<Entry> entries = new ArrayList<>();

        String sql = "SELECT * FROM entry WHERE topic_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, topicId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Entry entry = new Entry(
                        rs.getInt("id"),
                        rs.getInt("topic_id"),
                        rs.getString("content"),
                        rs.getTimestamp("created_at").toLocalDateTime(),
                        rs.getTimestamp("updated_at").toLocalDateTime()
                );

                entries.add(entry);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return entries;
    }
}