package com.example.secutiry.Service;

import com.example.secutiry.Model.User;
import com.example.secutiry.Repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;


    public void register(User user){
        user.setRole("USER");

        user.setPassword(new BCryptPasswordEncoder().encode(user.getPassword()));
        userRepository.save(user);
        // :)
    }

    public List<User> getAll(HttpServletRequest req){
        System.out.println("**Session id:"+req.getSession().getId());
        return userRepository.findAll();}
}
