package com.divyam.taskmanager.repository;

import com.divyam.taskmanager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repository interface for Task entity.
 * Provides built-in CRUD operations using Spring Data JPA.
 */
public interface TaskRepository extends JpaRepository<Task, Long> {

    /**
     * Fetches all tasks matching the given status.
     *
     * @param status task status (TODO, DONE, IN_PROGRESS)
     * @return list of tasks with matching status
     */
    List<Task> findByStatus(String status);
}