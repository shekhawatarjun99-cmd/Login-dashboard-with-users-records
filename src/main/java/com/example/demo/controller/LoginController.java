package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@Controller
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @GetMapping("/signout")
    public String logout() {
        System.out.println("User Logged Out");
        return "login";
    }

    @GetMapping("/users")
    public String showUsers(Model model) {

        List<User> users = userRepository.findAll();

        model.addAttribute("users", users);

        return "users";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password) {

        User user = userRepository.findByUsername(username);

        if (user != null &&
                passwordEncoder.matches(
                        password,
                        user.getPassword())) {

            System.out.println("LOGIN SUCCESS");

            return "home";
        }

        System.out.println("LOGIN FAILED");

        return "login";
    }

    @GetMapping("/edit/{id}")
    public String editUser(
            @PathVariable Long id,
            Model model) {

        User user = userRepository.findById(id).get();

        model.addAttribute("user", user);

        return "edit";
    }

    @PostMapping("/update")
    public String updateUser(
            @RequestParam Long id,
            @RequestParam String username,
            @RequestParam String password) {

        User user = userRepository.findById(id).get();

        user.setUsername(username);

        user.setPassword(
                passwordEncoder.encode(password)
        );

        userRepository.save(user);

        return "redirect:/users";
    }

    @GetMapping("/delete/{id}")
    public String deleteUser(
            @PathVariable Long id) {

        userRepository.deleteById(id);

        return "redirect:/users";
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String username,
            @RequestParam String password) {

        User user = new User();

        user.setUsername(username);

        user.setPassword(
                passwordEncoder.encode(password)
        );

        userRepository.save(user);

        return "redirect:/";
    }
}