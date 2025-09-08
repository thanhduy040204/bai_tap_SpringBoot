package com.cybersoft.demospringboot10.config;

import com.cybersoft.demospringboot10.service.TimeService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration // báo cho Spring biết đây là class cấu hin
public class AppConfig {
    @Bean // sẽ đăng kí TimeService vào Spring Context
    public TimeService timeService() {
        return new TimeService();
    }
}
