package com.redis.controller;

import com.redis.dao.UserDao;
import com.redis.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserDao userDao;

    // create user
    @PostMapping
    public User createUser(@RequestBody User user) {
        user.setUserId(UUID.randomUUID().toString());
        return userDao.saveUser(user);
    }

    // get user by user ID
    @GetMapping("/{id}")
    public User getUser(@PathVariable("id") String userId){
        return userDao.getUser(userId);
    }

    //find all
    @GetMapping
    public List<User> getAll(){

        Map<Object, Object> usersMap = userDao.findAll();

        //transferring all values to list
        Collection<Object> values = usersMap.values();
        List<User> users = values
                .stream()
                .map(value ->
                        (User) value)
                .collect(Collectors.toList());

        return users;
    }

    //delete
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable("id") String userId){
        userDao.delete(userId);
    }

}

