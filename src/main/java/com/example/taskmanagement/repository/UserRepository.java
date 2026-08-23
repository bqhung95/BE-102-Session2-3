package com.example.taskmanagement.repository;

import com.example.taskmanagement.entity.User;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    private List<User> users = new ArrayList<>();

    public UserRepository() {
        // Khởi tạo dữ liệu mẫu
        users.add(new User(1L, "Nguyen Van A", "a@email.com"));
        users.add(new User(2L, "Tran Thi B", "b@email.com"));
        users.add(new User(3L, "Le Van C", "c@email.com"));
        users.add(new User(4L, "Pham Thi D", "d@email.com"));
        users.add(new User(5L, "Hoang Van E", "e@email.com"));
    }

    public List<User> findAll() {
        return new ArrayList<>(users);
    }
}