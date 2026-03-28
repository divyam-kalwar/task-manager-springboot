package com.divyam.taskmanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

/**
 * Entity class representing a task in the system.
 * Maps to the "tasks" table in MySQL.
 */
@Entity
@Table(name = "tasks")
public class Task {

    /**
     * Unique identifier for each task.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Title of the task.
     */
    @NotBlank(message = "Title cannot be empty")
    private String title;

    /**
     * Detailed description of the task.
     */
    @NotBlank(message = "Description cannot be empty")
    private String description;

    /**
     * Current status of the task.
     * Example: TODO, IN_PROGRESS, DONE
     */
    @NotBlank(message = "Status cannot be empty")
    private String status;

    /**
     * Timestamp when task was created.
     */
    private LocalDateTime createdAt;

    /**
     * Automatically sets creation timestamp
     * before inserting into database.
     */
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    /**
     * @return task ID
     */
    public Long getId() {
        return id;
    }

    /**
     * @return task title
     */
    public String getTitle() {
        return title;
    }

    /**
     * @return task description
     */
    public String getDescription() {
        return description;
    }

    /**
     * @return task status
     */
    public String getStatus() {
        return status;
    }

    /**
     * @return task creation timestamp
     */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /**
     * @param id unique task ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @param title task title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * @param description task description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * @param status task status
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * @param createdAt task creation time
     */
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}