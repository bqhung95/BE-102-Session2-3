package com.example.taskmanagement.repository;

import com.example.taskmanagement.entity.Task;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {
    private List<Task> tasks = new ArrayList<>();

    public TaskRepository() {
        // Khởi tạo dữ liệu mẫu
        tasks.add(new Task(1L, "Hoan thanh bai tap", "Bai tap Java", "pending"));
        tasks.add(new Task(2L, "Tham gia meeting", "Meeting sprint", "done"));
        tasks.add(new Task(3L, "Viet bao cao", "Bao cao tuan", "in-progress"));
        tasks.add(new Task(4L, "Review code", "Code review team", "pending"));
        tasks.add(new Task(5L, "Deploy project", "Deploy len server", "done"));
    }

    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }
}