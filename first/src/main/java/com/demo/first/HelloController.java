package com.demo.first;

import com.demo.first.app.model.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//@RequestMapping("/api")
@RestController
@RequestMapping("/api")
public class HelloController {

     @GetMapping("/hello")
     public String sayHello() {
         return "Hello World!";
     }

// f    @GetMapping("user")
//    @RequestMapping(value = "/user", method= RequestMethod.GET )
    @GetMapping("user")
    public User getUser(){

         return new User(1, "John Doe", "john@example.com");
     }

}
