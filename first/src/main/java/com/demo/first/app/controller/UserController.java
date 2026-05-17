package com.demo.first.app.controller;

import com.demo.first.app.model.User;
import com.demo.first.app.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//import java.util.ArrayList;
//import java.util.HashMap;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
//import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    private UserService userService;

//    private Map<Integer, User> userDb = new HashMap<>();

      public UserController(UserService userService){
          this.userService = userService;
      }

      @PostMapping
      public ResponseEntity<User> createUser(@RequestBody User user){
//          System.out.println(user.getEmail());
//          userDb.putIfAbsent(user.getId(), user);
//          return ResponseEntity.status(HttpStatus.CREATED).body(user
//          );
         User createdUser =  userService.createUser(user);
         return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
      }

      @GetMapping
      public List<User> getAllUser(){
          return userService.getAllUsers();
      }

      // 1 -> John, john@gmail.com
     // 1 -> Alice, john@email.com
      @PutMapping
      public ResponseEntity<User> updateUser(@RequestBody User user){
//          if(!userDb.containsKey(user.getId()))
//               return ResponseEntity.notFound().build();
//                 return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//          userDb.put(user.getId(), user);
//          return ResponseEntity.status(HttpStatus.OK).body(user);
          User updated = userService.updateUser(user);
          if(updated==null)
              return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
          return ResponseEntity.ok(updated);
      }

      // /user/1  /user/2  /user/3
      @DeleteMapping("/{id}")
      public ResponseEntity<String> deleteUser(@PathVariable int id){
//          if(!userDb.containsKey(id))
//              return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//
//          userDb.remove(id);
//          return ResponseEntity.ok("User Deleted");

          boolean isDeleted = userService.deleteUser(id);
          if(!isDeleted)
              return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
          return ResponseEntity.noContent().build();

      }

      // /user/100, /user/400
      @GetMapping("/{userId}")
      public ResponseEntity<User> getUser(
              @PathVariable(value = "userId", required = false) int id){
//          if(!userDb.containsKey(id))
//              return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//          return ResponseEntity.ok(userDb.get(id));
        User user = userService.getUserById(id);
        if(user==null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(user);
      }

    @GetMapping("/{userId}/orders/{orderId}")
    public ResponseEntity<User> getUserOrder(
            @PathVariable("userId") int id, @PathVariable int orderId){
        User user = userService.getUserById(id);
        if(user==null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(user);

//        System.out.println("ORDER ID: "+ orderId);
//        if(!userDb.containsKey(id))
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//        return ResponseEntity.ok(userDb.get(id));
    }

//    @GetMapping({"/users", "/users/{id}"})


    // /search?name=john
    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUsers(
            @RequestParam(required = false, defaultValue = "lily") String name,
            @RequestParam(required = false, defaultValue = "email") String email){
//        System.out.println(name);
//        List<User> users = userDb.values().stream()
//                .filter(u -> u.getName().equalsIgnoreCase(name))
//                .filter(u -> u.getEmail().equalsIgnoreCase(email))
//                .toList();

        return ResponseEntity.ok(userService.searcUsers(name, email));
    }

    @GetMapping("/info/{id}")
    public String getInfo(
            @PathVariable int id,
            @RequestParam String name,
            @RequestHeader("User-Agent") String userAgent)
    {
          return "User agent: "+userAgent
                  + " : "+ id
                  + " : "+name;
    }

    // EXCEPTION HANDLING METHOD

//    @ExceptionHandler({IllegalArgumentException.class, NullPointerException.class})
//    public ResponseEntity<Map<String, Object>> handleIllegalArgumentException(
//            Exception exception
//    ){
//          Map<String, Object> errorResponse = new HashMap<>();
//          errorResponse.put("timestamp", LocalDateTime.now());
//          errorResponse.put("status", HttpStatus.BAD_REQUEST.value());
//          errorResponse.put("error", "Bad Request");
//          errorResponse.put("message", exception.getMessage());
//          return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
//    }
}

/*
{
    "timestamp": "2026-05-17T10:16:06.773Z",
    "status": 500,
    "error": "Internal Server Error",
    "path": "/user"
}
*/
