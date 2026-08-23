package com.example.taskmanagement.controller;

import com.example.taskmanagement.entity.Task;
import com.example.taskmanagement.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tasks")  // Base path
public class TaskController {

    private final TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    /**
     * GET /api/tasks -> Trả về tất cả tasks
     * GET /api/tasks?search=deploy -> Trả về tasks có title chứa "deploy"
     */
    @GetMapping
    public ResponseEntity<List<Task>> getTasks(
            @RequestParam(required = false) String search) {

        // Lấy tất cả tasks từ service
        List<Task> allTasks = taskService.findAll();

        // Lọc theo search nếu có
        List<Task> filteredTasks;
        if (search != null && !search.trim().isEmpty()) {
            // Sử dụng Stream API để lọc (không phân biệt hoa thường)
            filteredTasks = allTasks.stream()
                    .filter(task -> task.getTitle().toLowerCase()
                            .contains(search.toLowerCase().trim()))
                    .collect(Collectors.toList());
        } else {
            filteredTasks = allTasks;
        }

        // Trả về ResponseEntity với status 200 OK
        return ResponseEntity.ok(filteredTasks);
    }
}