package model;

import java.time.LocalDateTime;

public class Entry {

    private int id;
    private int topicId;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Entry(int topicId, String content) {
        this.topicId = topicId;
        this.content = content;
    }

    public Entry(int id, int topicId, String content, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.topicId = topicId;
        this.content = content;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public int getTopicId() {
        return topicId;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setTopicId(int topicId) {
        this.topicId = topicId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return id + " | TopicID: " + topicId + " | " + content + " | " + createdAt;
    }
}