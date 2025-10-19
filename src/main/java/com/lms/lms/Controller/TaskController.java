package com.lms.lms.Controller;



import com.lms.lms.DTO.TaskDTO;
import com.lms.lms.Model.Task;
import com.lms.lms.Repos.TaskRepo;
import com.lms.lms.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/tasks")

public class TaskController {

    @Autowired
    private TaskRepo taskRepo;

    @Autowired
    private TaskService scheduler;

    @PostMapping
    public String addTask(@RequestBody Task task) {
        taskRepo.save(task);
        return "Task added";
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepo.findAll();
    }

    @GetMapping("/schedule")
    public List<TaskDTO> getScheduledTasks() {
        List<Task> tasks = taskRepo.findAll();
        return scheduler.computeSchedule(tasks);
}
}
