package com.example.secutiry.Controller;


import com.example.secutiry.Api.ApiResponse;
import com.example.secutiry.Model.Todo;
import com.example.secutiry.Model.User;
import com.example.secutiry.Service.TodoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("api/v1/todo")
@RequiredArgsConstructor

public class TodoController {

    private final TodoService todoService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllTodo() {
        List<Todo> todo = todoService.getAllTodo();
        return ResponseEntity.status(200).body(todo);
    }

    @GetMapping("/get/todos")
    public ResponseEntity<?> getMyTodos(@AuthenticationPrincipal User user){
        return ResponseEntity.status(200).body(todoService.getMyTodos(user.getId()));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTodo(@AuthenticationPrincipal User user,@Valid @RequestBody Todo todo) {
        todoService.addTodo(user.getId(), todo);
        return ResponseEntity.status(200).body(new ApiResponse("todo added successfully"));
    }

    @PutMapping("/update/{todo_id}")
    public ResponseEntity<?> updateTodo(@AuthenticationPrincipal User user ,@PathVariable Integer todo_id, @RequestBody Todo todo) {
        todoService.updateTodo(user.getId(),todo_id, todo);
        return ResponseEntity.status(200).body(new ApiResponse("todo updated successfully"));
    }
    @DeleteMapping("/delete/{todo_id}")
    public ResponseEntity<?> deleteTodo(@AuthenticationPrincipal User user, @PathVariable Integer todo_id) {
        todoService.deleteTodo(user.getId(),todo_id);
        return ResponseEntity.status(200).body(new ApiResponse("todo deleted successfully"));
    }

    @GetMapping("/mine")
    public ResponseEntity<?> getMyTodo(@AuthenticationPrincipal User user){
        return ResponseEntity.status(200).body(todoService.getMyTodos(user.getId()));
    }
}