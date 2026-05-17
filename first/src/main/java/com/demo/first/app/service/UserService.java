package com.demo.first.app.service;

import com.demo.first.app.controller.UserController;
import com.demo.first.app.exceptions.UserNotFoundException;
import com.demo.first.app.model.User;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    private Map<Integer, User> userDb = new HashMap<>();
    private final Logger logger = LoggerFactory.getLogger(UserService.class);

    public User createUser(User user) {
        logger.info("Creating user.... INFO");
        logger.error("Creating user.... error");
        logger.debug("Creating user.... DEBUG");
        logger.trace("Creating user.... TRACE");
        logger.warn("Creating user.... WARN");
        System.out.println(user.getEmail());

        userDb.putIfAbsent(user.getId(), user);
        return user;
    }

    public User updateUser(User user) {
         if(!userDb.containsKey(user.getId())) {
//             throw new IllegalArgumentException("User with ID "+user.getId()+ " doesn't exist");
             logger.error("Error when finding user with id {}", user.getId());
             throw new UserNotFoundException("User with ID " + user.getId() + " doesn't exist");
         }
         userDb.put(user.getId(), user);
         return user;
    }

    public boolean deleteUser(int id) {
     if(!userDb.containsKey(id))
         throw new UserNotFoundException("User with ID "+ id + " doesn't exist");
     userDb.remove(id);
     return true;
    }

    public List<User> getAllUsers() {
        if(userDb.isEmpty()){
//            throw new NullPointerException("No users found in the database");
            throw new NullPointerException("No users found in the database");
        }
       return new ArrayList<>(userDb.values());
    }

    public User getUserById(int id) {
      return userDb.get(id);
    }

    public List<User> searcUsers(String name, String email) {
        return userDb.values().stream()
                .filter(u -> u.getName().equalsIgnoreCase(name))
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .toList();

    }
}
