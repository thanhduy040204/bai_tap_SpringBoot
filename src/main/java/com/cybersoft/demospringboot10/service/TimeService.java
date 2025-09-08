package com.cybersoft.demospringboot10.service;

import java.time.LocalDateTime;

public class TimeService {
    public String getCurrentTime() {
        //tra ve thgian hien tai
        return LocalDateTime.now().toString();
    }
}
