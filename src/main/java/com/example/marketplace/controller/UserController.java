package com.example.marketplace.controller;


import com.example.marketplace.entity.User;
import com.example.marketplace.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;


    @PostMapping("/register")
    public User register(@RequestBody User user)
    {
        return userService.registerUser(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody User user)
    {
        User existingUser=userService.findByEmail(user.getEmail());
        if(existingUser.getPassword().equals(user.getPassword()))
        {
            return existingUser;
        }
        throw new RuntimeException("Invalid password");
    }

}
