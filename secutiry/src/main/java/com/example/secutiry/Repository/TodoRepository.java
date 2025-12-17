package com.example.secutiry.Repository;


import com.example.secutiry.Model.Todo;
import com.example.secutiry.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface TodoRepository extends JpaRepository<Todo,Integer> {

    Todo findAllById(Integer id);
    List<Todo> findAllByUser(User user);
}