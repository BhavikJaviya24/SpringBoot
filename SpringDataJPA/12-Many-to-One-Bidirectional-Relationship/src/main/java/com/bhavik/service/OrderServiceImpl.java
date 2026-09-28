package com.bhavik.service;

import com.bhavik.entity.Customer;
import com.bhavik.entity.Order;
import com.bhavik.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("orderService")
public class OrderServiceImpl implements OrderService{

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public Order saveOrder(Order order, Customer customer) {
        order.setCustomer(customer);
        return orderRepository.save(order);
    }

    @Override
    public Order fetchOrderById(Long id) {
        return orderRepository.findById(id).get();
    }
}
