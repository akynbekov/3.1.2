package ru.itmentor.spring.boot_security.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.itmentor.spring.boot_security.demo.models.Role;
import ru.itmentor.spring.boot_security.demo.models.User;
import ru.itmentor.spring.boot_security.demo.service.RoleServiceImp;
import ru.itmentor.spring.boot_security.demo.service.UserServiceImp;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/admin")
public class adminController {
    private final UserServiceImp userService;
    private final RoleServiceImp roleService;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public adminController(UserServiceImp userService, RoleServiceImp roleService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.roleService = roleService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping()
    public String showAll(Model model) {
        model.addAttribute("users", userService.findAll());
        return "adminPage";
    }

    @GetMapping("/newUser")
    public String newUser(Model model) {
        User user = new User();
        List<Role> allRoles = roleService.allRoles();
        model.addAttribute("user", user);
        model.addAttribute("allRoles", allRoles);
        return "newUser";
    }

    @PostMapping("/newUser")
    public String createUser(@ModelAttribute("user") User user, @RequestParam("selectedRoles") Long[] selectedRoles) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Set<Role> roles = new HashSet<>();
        for (Long roleID : selectedRoles) {
            Role roleObject = roleService.findRoleById(roleID);
            if (roleObject != null) {
                roles.add(roleObject);
            }
        }
        user.setRoles(roles);
        userService.save(user);
        return "redirect:/admin";
    }

    @GetMapping("/{id}/edit")
    public String editUser(@PathVariable("id") Long id, Model model) {
        User user = userService.findById(id);
        List<Role>role =roleService.allRoles();
        model.addAttribute("user", user);
        model.addAttribute("roles", role);
        return "editUser";
    }

    @PostMapping("/{id}/edit")
    public String updateUser(@ModelAttribute("user") User user, @PathVariable("id") Long id) {
        userService.update(id, user);
        return "redirect:/admin";
    }

    @GetMapping("delete/{id}")
    public String deleteUser(@PathVariable("id") Long id) {
        userService.delete(id);
        return "redirect:/admin";
    }

    @GetMapping("{id}/info")
    public String userInfo(@PathVariable("id") Long id, Model model) {
        model.addAttribute("user", userService.findById(id));
        return "userInfo";
    }

}