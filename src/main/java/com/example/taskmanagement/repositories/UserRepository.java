package com.example.taskmanagement.repositories;

import com.example.taskmanagement.models.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class UserRepository {
    private final List<User> users;
    public UserRepository() {
        users = new ArrayList<>();

        users.add(new User(1, "Nguyen A", "a@gmail.com", "admin"));
        users.add(new User(2, "Vo B", "a@gmail.com", "member"));
        users.add(new User(3, "Tran C", "a@gmail.com", "member"));
    }
    public List<User> findAll() {
        return users;
    }

    public User findById(int id) {
        return users.stream().filter(user -> user.getId() == id).findFirst().orElse(null);
    }

}
