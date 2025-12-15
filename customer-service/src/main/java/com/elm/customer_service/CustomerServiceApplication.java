package com.elm.customer_service;

import com.elm.customer_service.entities.Customer;
import com.elm.customer_service.repositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
@EnableDiscoveryClient
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CustomerRepository repository) {
        return args -> {
            repository.saveAll(List.of(
                    Customer.builder().name("abderr").email("elm@gmail.com").phone("1234567").build(),
                    Customer.builder().name("abderr").email("elm@gmail.com").phone("1234567").build(),
                    Customer.builder().name("abderr").email("elm@gmail.com").phone("1234567").build()
            ));

            repository.findAll().forEach(System.out::println);
        };
    }

}
