package com.elm.customer_service.entities;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "fullCustomer", types = { Customer.class })
public interface CustomerProjection {
Long getId();
String getName();
String getEmail();
String getPhone();
}
