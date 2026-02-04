package com.web.logger.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.web.logger.entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // Basic CRUD methods are already included!
}