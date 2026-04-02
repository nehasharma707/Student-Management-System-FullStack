package com.student.student_management;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserRepository repo;

    // LOGIN
    @PostMapping("/login")
    public String login(@RequestBody User user) {
        User u = repo.findByUsernameAndPassword(user.getUsername(), user.getPassword());

        if (u != null) {
            return "SUCCESS";
        } else {
            return "FAIL";
        }
    }

    // REGISTER (optional but useful)
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return repo.save(user);
    }
}