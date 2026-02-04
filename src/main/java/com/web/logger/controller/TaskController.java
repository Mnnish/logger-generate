package com.web.logger.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.web.logger.entity.Task;
import com.web.logger.repository.TaskRepository;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/tasks")
@Slf4j
public class TaskController {

	@Autowired
	private TaskRepository taskRepository;

	// 1. CREATE (Works with DB)
	@PostMapping
	public Task createTask(@RequestBody Task task) {
		log.info("DB OPERATION: Saving new task to PostgreSQL: {}", task.getTitle());
		return taskRepository.save(task);
	}

	// 2. READ (Works with DB)
	@GetMapping
	public List<Task> getAllTasks() {
		log.info("DB OPERATION: Fetching all tasks from PostgreSQL");
		return taskRepository.findAll();
	}

	// 3. UPDATE (Fixed to save to DB)
	@PutMapping("/{id}")
	public Task updateTask(@PathVariable Long id, @RequestBody Task taskDetails) {
		log.warn("CRUD OPERATION: Updating task ID: {}", id);

		// Find existing task, update it, and save back to DB
		return taskRepository.findById(id).map(task -> {
			task.setTitle(taskDetails.getTitle());
			task.setCompleted(taskDetails.isCompleted());
			return taskRepository.save(task);
		}).orElseThrow(() -> new RuntimeException("Task not found with id " + id));
	}

	// 4. DELETE (Fixed to delete from DB)
	@DeleteMapping("/{id}")
	public String deleteTask(@PathVariable Long id) {
		log.error("CRUD OPERATION: Deleting task ID: {} from PostgreSQL", id);

		taskRepository.deleteById(id); // This actually deletes from Postgres!
		return "Task " + id + " deleted successfully from Database";
	}
}