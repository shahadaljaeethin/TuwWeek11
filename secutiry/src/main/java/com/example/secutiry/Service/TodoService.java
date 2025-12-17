package com.example.secutiry.Service;

import com.example.secutiry.Api.ApiException;
import com.example.secutiry.Model.Todo;
import com.example.secutiry.Model.User;
import com.example.secutiry.Repository.TodoRepository;
import com.example.secutiry.Repository.AuthRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;
    private final AuthRepository authRepository;



    public List<Todo> getAllTodo() {
        return todoRepository.findAll();
    }

    public List<Todo> getMyTodos(Integer user_id){
        User user= authRepository.findUserById(user_id);

        if(user==null){
            throw new ApiException("user not found");
        }
        return todoRepository.findAllByUser(user);
    }


    public void addTodo(Integer user_id,Todo  todo) {

        User user =authRepository.findUserById(user_id);
        if (user==null){
            throw new ApiException("user not authorized");
        }
        todo.setUser(user);
        todoRepository.save(todo);

    }



    public void updateTodo(Integer user_id,Integer todo_id ,Todo todo){
        Todo todos=todoRepository.findAllById(todo_id);
        User user=authRepository.findUserById(user_id);


        if(user==null){
            throw new ApiException("user not found");
        }
        if(todos==null){
            throw new ApiException("todo not found");

        }
        if(todos.getUser().getId()!=user_id){
            throw new ApiException("cant update");
        }

        todoRepository.save(todos);
    }


    public void deleteTodo(Integer user_id,Integer todo_id){
        Todo todos=todoRepository.findAllById(todo_id);
        User user=authRepository.findUserById(user_id);
        if(user==null){
            throw new ApiException("user not found");
        }
        if(todos == null){
            throw new ApiException("todos not found");
        }
        if(todos.getUser().getId()!=user_id){
            throw new ApiException("cant delete");
        }
        todoRepository.delete(todos);
    }









}