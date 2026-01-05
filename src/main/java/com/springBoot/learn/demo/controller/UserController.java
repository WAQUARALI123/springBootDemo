package com.springBoot.learn.demo.controller;

import com.springBoot.learn.demo.entity.User;
import com.springBoot.learn.demo.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequestMapping("/user")
@RestController
public class UserController {

    private UserService userService = new UserService();
    private Map<Integer, User> userDb = new HashMap<>();

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping
    public ResponseEntity<User > createUser(@RequestBody User user){

    User createdUser = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @PutMapping
 public ResponseEntity<User> updateString(@RequestBody User user){

        User updated = userService.updatedUser(user);
        if(updated == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return  ResponseEntity.ok(user);
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<String> deleteUser(@PathVariable int id){

        boolean isDeleted = userService.deletedUser(id);
        if (!isDeleted)
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("User Not Found");
        return  ResponseEntity.status(HttpStatus.NO_CONTENT).body("User Deleted");
 }

 @GetMapping
    public ResponseEntity<List<User>> getUser() {

        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id){

        User user = userService.getUserById(id);
        if(user == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();

        return ResponseEntity.status(HttpStatus.OK).body(userDb.get(id));
        //return ResponseEntity.ok(userDb.get(id));
    }

    @GetMapping("/{id}/orders/{orderId}")
    public ResponseEntity<User> getUserOrder(@PathVariable int id, @PathVariable int orderId){

        System.out.println("ORDER ID :" +orderId);

        User user = userService.getUserById(id);
        if(user == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();

        return ResponseEntity.status(HttpStatus.OK).body(userDb.get(id));
        //return ResponseEntity.ok(userDb.get(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUsers(@RequestParam String name) {
        return ResponseEntity.ok(userService.searchusers(name));
    }


    @GetMapping("/info")
    public ResponseEntity<String> getInfo(@RequestHeader("User-Agent") String userAgent){

        return ResponseEntity.ok("User Agent: "+ userAgent);
    }


}
