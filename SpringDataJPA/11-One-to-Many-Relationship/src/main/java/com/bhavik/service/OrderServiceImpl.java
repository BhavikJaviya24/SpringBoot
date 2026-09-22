package com.bhavik.service;

import com.bhavik.entity.Order;
import com.bhavik.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("orderService")
public class OrderServiceImpl implements OrderService{

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public Order fetchOrderById(Long id) {
        return orderRepository.findById(id).get();
    }
}
