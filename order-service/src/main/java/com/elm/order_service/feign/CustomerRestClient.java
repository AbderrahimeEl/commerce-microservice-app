package com.elm.order_service.feign;

import com.elm.order_service.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service")
public interface CustomerRestClient {
    @GetMapping("/customers/{id}?projection=fullCustomer")
    Customer getCustomerById(@PathVariable("id") Long id);

    @GetMapping("/customers?projection=fullCustomer")
    PagedModel<Customer> getAllCustomers();
}
