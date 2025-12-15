package com.elm.order_service.feign;

import feign.Logger;
import feign.slf4j.Slf4jLogger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig {

    @Bean
    Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL;  // Most detailed logging
    }
//    // Optional: Custom logger
//    @Bean
//    public Logger feignLogger() {
//        return new Slf4jLogger();
//    }
}