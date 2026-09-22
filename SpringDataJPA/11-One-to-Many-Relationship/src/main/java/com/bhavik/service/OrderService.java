package com.bhavik.service;

import com.bhavik.entity.Order;

public interface OrderService {
    public Order fetchOrderById(Long id);
}
