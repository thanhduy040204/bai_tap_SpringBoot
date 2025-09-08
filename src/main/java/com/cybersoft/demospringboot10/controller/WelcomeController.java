package com.cybersoft.demospringboot10.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {
    @GetMapping("/welcome/{username}")
    public String welcome(
            @PathVariable String username, // lấy từ URL path
            @RequestParam(defaultValue = "en") String lang //lấy từ query string
    ){
        if("vi".equalsIgnoreCase(lang)){
            return "Xin chào, "+username;
        }else return "Hello, "+username;
    }
}

// chú thích :
// ?lang=en hoặc ?lang=vi → @RequestParam sẽ đọc tham số query string.
// defaultValue = "en" : nghĩa là nếu không truyền lang thì mặc định là en
