package com.springBoot.learn.demo.controller;

import com.springBoot.learn.demo.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequestMapping("/user")
@RestController
public class UserController {

    private Map<Integer, User> userDb = new HashMap<>();

    @PostMapping
    public String createUser(@RequestBody User user){

        System.out.println("Email : "+ user.getEmail());
        userDb.putIfAbsent(user.getId(),user);
        return "User Created";
    }

    @PutMapping
 public ResponseEntity<String> updateString(@RequestBody User user){

        if (userDb.containsKey(user.getId())){

            userDb.put(user.getId(), user);
        }

        return  ResponseEntity.ok("update successfully");
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<String> deleteUser(@PathVariable int id){

        userDb.remove(id);
        return  ResponseEntity.ok("User Deleted");
 }

 @GetMapping
    public ResponseEntity<List<User>> getUser() {
        return ResponseEntity.ok(new ArrayList<>(userDb.values()));
    }


}
