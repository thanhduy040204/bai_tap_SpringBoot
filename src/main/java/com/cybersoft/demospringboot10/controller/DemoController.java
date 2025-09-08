package com.cybersoft.demospringboot10.controller;

import com.cybersoft.demospringboot10.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/demo")
public class DemoController {

    @Qualifier("nguyenvana") //@Qualifier sẽ ưu tiên lấy Bean có tên tương ứng
    @Autowired //  Khai báo cho Spring biết cần lấy Bean User đã được khởi tạo và lưu trong IOC Container
    private User user;

    @GetMapping
    public String demo(){
//        user.setName("Nguyen Van B");
        return "Demo controller" +user.getName();
    }
}
