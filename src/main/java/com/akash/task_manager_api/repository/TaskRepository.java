package com.akash.task_manager_api.repository;

import com.akash.task_manager_api.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}