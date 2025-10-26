package com.simplilearn.spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.ModelAndView;

import com.simplilearn.spring.model.User;

@Controller
public class ShowController {

    @GetMapping("/")
    String showHome() {
        return "home";
    }

    @GetMapping("/list")
    String listUsers() {
        return "list";
    }

    @GetMapping("/add")
    String addUser(User user) {
        return "add";
    }

    @GetMapping("/edit/{id}")
    ModelAndView editUser(@PathVariable int id, User user) {

        user.setIdUser(id);

        return new ModelAndView("edit");
    }

}