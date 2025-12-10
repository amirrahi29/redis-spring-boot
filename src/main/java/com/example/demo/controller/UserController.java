package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserCacheService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/redis")
public class UserController {

    @Autowired
    private UserCacheService service;

    @PostMapping("/save/{key}")
    public String save(@PathVariable String key, @RequestBody User user) {
        service.saveUser(key, user);
        return "Saved to Redis!";
    }

    @GetMapping("/get/{key}")
    public User get(@PathVariable String key) {
        return service.getUser(key);
    }

    @DeleteMapping("/delete/{key}")
    public String delete(@PathVariable String key) {
        service.deleteUser(key);
        return "Deleted!";
    }

    @GetMapping("/all")
    public List<User> getAll() {
        return service.getAllUsers();
    }
}

