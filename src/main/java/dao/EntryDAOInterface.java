package dao;

import model.Entry;
import java.util.ArrayList;

public interface EntryDAOInterface {

    boolean insertEntry(Entry entry);

    ArrayList<Entry> fetchAllEntries();

    ArrayList<Entry> fetchEntriesByTopic(int topicId);
}