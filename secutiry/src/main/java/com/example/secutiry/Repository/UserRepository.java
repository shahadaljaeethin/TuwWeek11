package com.example.secutiry.Repository;

import com.example.secutiry.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {

        User findUserById(Integer id);

}
