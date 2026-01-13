package com.estevao.taskmaneger.repository;

import com.estevao.taskmaneger.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
