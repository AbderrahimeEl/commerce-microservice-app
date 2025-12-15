package com.elm.order_service;

import com.elm.order_service.entities.Order;
import com.elm.order_service.entities.ProductItem;
import com.elm.order_service.feign.CustomerRestClient;
import com.elm.order_service.feign.ProductRestClient;
import com.elm.order_service.model.Customer;
import com.elm.order_service.model.Product;
import com.elm.order_service.repositories.OrderRepository;
import com.elm.order_service.repositories.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.elm.order_service.feign",defaultConfiguration = com.elm.order_service.feign.FeignConfig.class)
public class OrderServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderServiceApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(
			OrderRepository orderRepository,
			ProductItemRepository productItemRepository,
			CustomerRestClient customerRestClient,
			ProductRestClient productRestClient
			)
	{
		return args -> {
			Random random = new Random();
			List<Product>  products = productRestClient.getAllProducts().getContent().stream().toList();
			List<Customer>  customers = customerRestClient.getAllCustomers().getContent().stream().toList();
			Long customerId = 1L;
			Customer customer = customerRestClient.getCustomerById(customerId);
			customers.forEach(c-> System.out.println(c.getName()+"   "+c.getId()));
			products.forEach(p -> System.out.println(p.getName()+" "+p.getPrice()+" "+p.getId()));

			for (int i = 0; i < 24; i++) {
				Order order = Order.builder()
						.customerId(customers.get(random.nextInt(customers.size())).getId())
						.description("makayn la description la walo " + i)
						.orderDate(LocalDate.now())
						.build();
				Order savedOrder = orderRepository.save(order);
				for (int j=0; j<products.size(); j++) {
					if(Math.random()>0.75){
					ProductItem productItem = ProductItem.builder()
							.order(savedOrder)
							.productId(products.get(j).getId())
							.quantity(1+random.nextInt(10)	)
							.unitPrice(products.get(j).getPrice())
							.build();
					productItemRepository.save(productItem);
				}
				}
			}
		};
	}
}
