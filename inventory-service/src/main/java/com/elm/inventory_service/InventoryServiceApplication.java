package com.elm.inventory_service;

import com.elm.inventory_service.entities.Product;
import com.elm.inventory_service.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
@EnableDiscoveryClient
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(ProductRepository productRepository) {
		return args -> {
			productRepository.saveAll(
					List.of(
							Product.builder().name("laptop").description("pc zwin ").quantity(3).price(20000.0).build(),
							Product.builder().name("lapto").description("pc zwin ").quantity(3).price(20000.0).build(),
							Product.builder().name("laptp").description("pc zwin ").quantity(3).price(20000.0).build(),
							Product.builder().name("lapop").description("pc zwin ").quantity(3).price(20000.0).build(),
							Product.builder().name("latop").description("pc zwin ").quantity(3).price(20000.0).build(),
							Product.builder().name("lptop").description("pc zwin ").quantity(3).price(20000.0).build(),
							Product.builder().name("laptop").description("pc zwin ").quantity(3).price(20000.0).build(),
							Product.builder().name("laptop").description("pc zwin ").quantity(3).price(20000.0).build()
					)
			);
		};
	}
}
