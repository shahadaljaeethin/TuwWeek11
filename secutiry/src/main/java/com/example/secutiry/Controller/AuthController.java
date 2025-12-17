package com.example.secutiry.Controller;

import com.example.secutiry.Api.ApiResponse;
import com.example.secutiry.Model.User;

import com.example.secutiry.Service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid User user){
        authService.register(user);
        return ResponseEntity.status(200).body(new ApiResponse("user added successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity<?>getAll(){return  ResponseEntity.status(200).body(authService.getAll());}
}