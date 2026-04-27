package com.ToDoApp.ToDoApp.controller;

import com.ToDoApp.ToDoApp.model.task;
import com.ToDoApp.ToDoApp.service.taskservice;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class taskcontroller {
    private final taskservice Taskservice;

    public taskcontroller(taskservice taskservice) {
        Taskservice = taskservice;
    }

    @GetMapping
    public String gettask(Model model) {
        List<task> task = Taskservice.getAllTask();
        model.addAttribute("task", task);
        return "task";
    }

    @PostMapping
    public String createtask(@RequestParam String title) {
        Taskservice.CreatTask(title);
        return "redirect:/";
    }

    @GetMapping("/{id}/delete")
    public String deletetask(@PathVariable Long id) {
        Taskservice.deleteTask(id);
        return "redirect:/";
    }

    @GetMapping("/{id}/toggle")
    public String toggletask(@PathVariable Long id) {
        Taskservice.ToggleTask(id);
        return "redirect:/";
    }
}
