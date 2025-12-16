package com.example.secutiry.Controller;

import com.example.secutiry.Model.User;
import com.example.secutiry.Service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/sec")
public class UserController {
    private final UserService userService;


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid User user){
        userService.register(user);
        return ResponseEntity.status(200).body("Registered successfully");
    }
    @GetMapping("/get")
    public ResponseEntity<?> getAll(HttpServletRequest req){
        return ResponseEntity.status(200).body(userService.getAll(req));
    }

}
