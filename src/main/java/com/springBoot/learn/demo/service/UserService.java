package com.springBoot.learn.demo.service;

import com.springBoot.learn.demo.controller.UserController;
import com.springBoot.learn.demo.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class UserService {

     private final Logger logger= LoggerFactory.getLogger(UserService.class);

    private Map<Integer, User> userDb = new HashMap<>();


    public User createUser(User user) {

        logger.info("Creating user... INFO");
        logger.debug("CREATING user... DEBUG");
        logger.trace("CREATING user... TRACE");
        logger.warn("CREATING user... WARN");
        logger.error("CREATING error... error");
        System.out.println("User : "+ user.getEmail());
        userDb.putIfAbsent(user.getId(),user);
        return user;
    }

    public User updatedUser(User user) {

        if (!userDb.containsKey(user.getId())){
            logger.error("Error when finding user id{} ", user.getId());
            throw new IllegalArgumentException("User with ID "+ user.getId() +"does not exist");
        }
        userDb.put(user.getId(), user);
        return user;

    }

    public boolean deletedUser(int id) {

        if (!userDb.containsKey(id))
            return false;
        userDb.remove(id);
        return true;
    }

    public List<User> getAllUsers() {
        if(userDb.isEmpty())
            throw new NullPointerException("No users found in the data base");
        return (new ArrayList<>(userDb.values()));
    }

    public User getUserById(int id) {
        return userDb.get(id);
    }

    public List<User> searchusers(String name) {
        return userDb.values().stream()
                .filter(user -> user.getName().equalsIgnoreCase(name))
                .toList();
    }

}
