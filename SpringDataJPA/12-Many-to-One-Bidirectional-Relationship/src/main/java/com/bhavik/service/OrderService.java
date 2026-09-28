package com.bhavik.service;

import com.bhavik.entity.Customer;
import com.bhavik.entity.Order;

public interface OrderService {
    public Order saveOrder(Order order, Customer customer);
    public Order fetchOrderById(Long id);
}
