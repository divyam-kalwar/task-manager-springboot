package com.divyam.taskmanager.controller;

import com.divyam.taskmanager.model.Task;
import com.divyam.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing task-related operations.
 * Provides APIs for creating, retrieving, updating,
 * deleting, filtering, and paginating tasks.
 */
@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    /**
     * Creates a new task.
     *
     * @param task the task object received in request body
     * @return the created task saved in database
     */
    @PostMapping
    public Task createTask(@Valid @RequestBody Task task) {
        return taskService.createTask(task);
    }

    /**
     * Fetches all tasks from the database.
     *
     * @return list of all tasks
     */
    @GetMapping("/all")
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    /**
     * Fetches tasks filtered by status.
     *
     * @param status the task status (TODO, DONE, IN_PROGRESS)
     * @return list of matching tasks
     */
    @GetMapping("/status/{status}")
    public List<Task> getTasksByStatus(@PathVariable String status) {
        return taskService.getTasksByStatus(status);
    }

    /**
     * Updates an existing task by ID.
     *
     * @param id   the ID of task to update
     * @param task the updated task data
     * @return updated task object
     */
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @Valid @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    /**
     * Deletes a task by ID.
     *
     * @param id the task ID
     * @return success message
     */
    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "Task deleted successfully";
    }

    /**
     * Fetches tasks with pagination and sorting.
     *
     * @param page   page number starting from 0
     * @param size   number of records per page
     * @param sortBy field name to sort by
     * @return paginated task response
     */
    @GetMapping("/paginated")
    public Page<Task> getTasksPaginated(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String sortBy
    ) {
        return taskService.getTasksPaginated(page, size, sortBy);
    }
}