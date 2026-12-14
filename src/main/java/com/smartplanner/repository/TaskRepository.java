package com.smartplanner.repository;
import com.smartplanner.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TaskRepository extends JpaRepository<Task, Long> { }
