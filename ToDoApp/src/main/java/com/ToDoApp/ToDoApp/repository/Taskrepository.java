package com.ToDoApp.ToDoApp.repository;

import com.ToDoApp.ToDoApp.model.task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Taskrepository extends JpaRepository<task,Long> {
}
