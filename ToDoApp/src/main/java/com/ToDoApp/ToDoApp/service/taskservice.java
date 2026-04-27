package com.ToDoApp.ToDoApp.service;

import com.ToDoApp.ToDoApp.model.task;
import com.ToDoApp.ToDoApp.repository.Taskrepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class taskservice {

    private final Taskrepository repo;

    public taskservice(Taskrepository repo) {
        this.repo = repo;
    }
    public List<task> getAllTask(){
        return repo.findAll();

    }

    public void CreatTask(String title) {
        task Task=new task();
        Task.setTitle(title);
        Task.setCompleted(false);
        repo.save(Task);

    }

    public void deleteTask(Long id) {
        repo.deleteById(id);
    }

    public void ToggleTask(Long id) {
        task Task= repo.findById(id).orElseThrow(()->new IllegalArgumentException("invalid task"));
        Task.setCompleted(!Task.isCompleted());
        repo.save(Task);
    }
}
