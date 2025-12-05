package com.example.Ecommerce_Demo.Controller;

import com.example.Ecommerce_Demo.Model.User;
import com.example.Ecommerce_Demo.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user){
        User savedUser = userService.registerUser(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @GetMapping("/getAllUser")
    public ResponseEntity<List<User>> getAllUser(){
        List<User> getAllUser = userService.getAllUser();
        return new ResponseEntity<>(getAllUser, HttpStatus.OK);
    }

    @GetMapping("/findUser/{id}")
    public ResponseEntity<User> findById(@PathVariable Long id){
        User findById = userService.findById(id);
        return new ResponseEntity<>(findById, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        userService.deleteById(id);
        return ResponseEntity.ok("User deleted");
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user){
        User updatedUser = userService.UpdateUser(id, user);
        return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }
}
