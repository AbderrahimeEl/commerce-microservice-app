package com.elm.order_service.web;


import com.elm.order_service.entities.Order;
import com.elm.order_service.feign.CustomerRestClient;
import com.elm.order_service.feign.ProductRestClient;
import com.elm.order_service.model.Customer;
import com.elm.order_service.model.Product;
import com.elm.order_service.repositories.OrderRepository;
import com.elm.order_service.repositories.ProductItemRepository;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
@AllArgsConstructor

@RestController
public class FullOrderController {
    OrderRepository orderRepository;
    ProductItemRepository productItemRepository;
    CustomerRestClient customerRestClient;
    ProductRestClient productRestClient;

    @GetMapping("/fullOrder/{id}")
    public Order getOrder(@PathVariable("id") Long id) {
        Order order = orderRepository.findById(id).get();
        Customer customer = customerRestClient.getCustomerById(order.getCustomerId());
        order.setCustomer(customer);
        order.getItems().forEach(item -> {
            Product product = productRestClient.getProductById(item.getProductId());
            item.setProduct(product);
        });
        return order;
    }

}
