package com.pratyush.demo.controller;


import com.pratyush.demo.model.User;
import com.pratyush.demo.service.UserService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private  UserService userService;

    @GetMapping
    public List<User> getAllUsers(){
       return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable long id){
        return  userService.getUserById(id);
    }

    @PostMapping
    public User createUser(@RequestBody User user){
        return  userService.createUser(user);
    }

    @PutMapping("/{id}")
    public  User updateUser(@PathVariable long id ,@RequestBody User user){
        return  userService.updateUserData(id,user);

    }

    @DeleteMapping("/{id}")
    public void deleteUserById(@PathVariable long id){
         userService.deleteUser(id);
    }

}
