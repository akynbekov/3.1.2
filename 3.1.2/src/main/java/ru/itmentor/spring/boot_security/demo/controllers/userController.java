package ru.itmentor.spring.boot_security.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.itmentor.spring.boot_security.demo.service.UserServiceImp;

import java.security.Principal;

@Controller
public class userController {
    private final UserServiceImp userService;

    @Autowired
    public userController(UserServiceImp userService) {
        this.userService = userService;
    }

    @GetMapping("/user")
    public String user(Model model, Principal principal) {
        Long id = userService.getUsername(principal.getName()).getId();
        model.addAttribute("user", userService.findById(id));
        return "user";
    }
}