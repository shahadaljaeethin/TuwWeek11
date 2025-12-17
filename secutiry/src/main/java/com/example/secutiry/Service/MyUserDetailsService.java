package com.example.secutiry.Service;


import com.example.secutiry.Api.ApiException;
import com.example.secutiry.Model.User;
import com.example.secutiry.Repository.AuthRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import org.springframework.security.core.userdetails.UsernameNotFoundException;

@RequiredArgsConstructor
@Service
public class MyUserDetailsService implements UserDetailsService {
    private final AuthRepository authRepository;
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        User user =authRepository.findUserByUsername(username);
        if(user==null){
            throw new ApiException("wrong username or password");
        }
        return user;
    }
}