package com.simplilearn.spring.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.simplilearn.spring.model.User;
import com.simplilearn.spring.service.UserService;

@RestController
public class UserController {

    UserService service;

    UserController(UserService service){
        this.service = service;
    }

    @GetMapping("/users")
    List<User> listUsers() {
        return service.findAll();
    }

    @PostMapping("/users")
    void saveUser(@RequestBody User user) {

        service.save(user);
    }

    @GetMapping("/users/{id}")
    Optional<User> findUser(@PathVariable int id) {

        return service.findById(id);
    }

    @GetMapping("/users/{id}/{username}")
    Optional<User> findByUsername(@PathVariable int id, @PathVariable String username) {
        User user = new User();
        user.setIdUser(id);
        user.setUsername(username);
        return service.findByUsername(user);
    }

    @PutMapping("/users")
    void updateUser(@RequestBody User user) {
        service.update(user);
    }

    @DeleteMapping("/users/{id}")
    void deleteUser(@PathVariable int id) {
        service.delete(id);
    }



}