package com.example.taskmanagement.controller;

import com.example.taskmanagement.entity.User;
import com.example.taskmanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")  // Base path
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * GET /api/users -> Trả về tất cả users
     * GET /api/users?search=nguyen -> Trả về users có tên chứa "nguyen" (không phân biệt hoa thường)
     */
    @GetMapping
    public ResponseEntity<List<User>> getUsers(
            @RequestParam(required = false) String search) {

        // Lấy tất cả users từ service
        List<User> allUsers = userService.findAll();

        // Lọc theo search nếu có
        List<User> filteredUsers;
        if (search != null && !search.trim().isEmpty()) {
            // Sử dụng Stream API để lọc
            filteredUsers = allUsers.stream()
                    .filter(user -> user.getName().toLowerCase()
                            .contains(search.toLowerCase().trim()))
                    .collect(Collectors.toList());
        } else {
            filteredUsers = allUsers;
        }

        // Trả về ResponseEntity với status 200 OK
        return ResponseEntity.ok(filteredUsers);
        // Tương đương với: return new ResponseEntity<>(filteredUsers, HttpStatus.OK);
    }
}