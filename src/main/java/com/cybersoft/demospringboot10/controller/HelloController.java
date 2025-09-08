package com.cybersoft.demospringboot10.controller;

import com.cybersoft.demospringboot10.entity.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 * Dùng để khai báo cho springboot biết đây là nơi khai báo đường dẫn
 * @Controller: -Khai báo cho spring biết đây là  đường dẫn và trả về file html (giao diện người dùng)
 * @ResponseBody: -Khai báo cho spring biết đây là đường dẫn và trả về dữ liệu (json,xml)
 *
 * @RestController: -Khai báo cho spring biết đây là đường dẫn và trả về dữ liệu (json,xml)
 *
 * @RequestMapping: khai báo đường dẫn
 */

@RestController
@RequestMapping("/hello")
public class HelloController {

    private final User user;
    public HelloController(User user) {
        this.user = user;
    }


    // định nghĩa đường dẫn
//    @RequestMapping(value = "/hello" ,method = RequestMethod.GET)
    @GetMapping //hello
    public String hello(){
        return "Hello SpringBoot10 " + user.getName();
    }

 //   @RequestMapping(value = "/hello/bc10" ,method = RequestMethod.GET)
    @GetMapping ("/bc10")
    public String helloBC10(){
        return "Hello BC 10";
    }


}
