package com.kaif.csrfdemo;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class MyController {

    Map<String,String> map = new HashMap<>();

    @GetMapping("/public")
    public String publicMethod(){
        return "hello from public method";
    }

    @PostMapping("/addUser")
    public String postMethod(@RequestBody Map<String,String> user){
        map.put(user.get("username"),user.get("password"));
        return "user added successfully";
    }

}
