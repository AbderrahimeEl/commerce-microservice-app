package com.elm.order_service.entities;

import com.elm.order_service.model.Customer;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "customer_orders")
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    private LocalDate orderDate;
    @JsonManagedReference
    @OneToMany(mappedBy = "order")
    private List<ProductItem> items = new ArrayList<ProductItem>();
    @Transient private Customer customer;
    private Long customerId;
}
