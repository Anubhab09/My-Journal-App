package com.asprojects.myjournalapp.controller;

import com.asprojects.myjournalapp.entity.User;
import com.asprojects.myjournalapp.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
public class PublicController {
    private final UserService userService;

    public PublicController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/health-check")
    public String healthCheck(){
        return "OK";
    }
    @PostMapping("/create-user")
    public void createUser(User user){
        userService.saveUser(user);
    }
}
