package com.bhavik.runners;

import com.bhavik.entity.Customer;
import com.bhavik.entity.Order;
import com.bhavik.entity.OrderStatus;
import com.bhavik.service.CustomerService;
import com.bhavik.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Component
public class Runner implements ApplicationRunner {

    @Autowired
    private CustomerService customerService;
    @Autowired
    private OrderService orderService;

    @Transactional
    @Override
    public void run(ApplicationArguments args) throws Exception {

        /*
        Customer customer = new Customer();
        customer.setName("CCC");
        customer.setPhone(9999999999L);

//        Order order1 = new Order();
//        order1.setDatePurchased(LocalDate.now());
//        order1.setOrderStatus(OrderStatus.ORDERED);
//
//        Order order2 = new Order();
//        order2.setDatePurchased(LocalDate.now());
//        order2.setOrderStatus(OrderStatus.DELIVERED);

        customer.setOrders(List.of(
                Order.builder().datePurchased(LocalDate.now()).orderStatus(OrderStatus.ORDERED).customer(customer).build(),
                Order.builder().datePurchased(LocalDate.now()).orderStatus(OrderStatus.PROCESSED).customer(customer).build()));

        customer = customerService.saveCustomer(customer);
        System.out.println("Customer saved with id: " + customer.getId());

         */
        /*
            * Spring/Hibernate will deal with foreign key through owning side only - in this project, owning side is Order.
            * So when you save Customer, Order will be saved as well, but foreign key in orders table will be null because
              customer is not the owning side.
            * To avoid NULL set customer in orders-> order.setCustomer(customer). (both entities must be set)
         */
//----------------------------------------------------------------------------------------------------------------------------

        Customer customer = new Customer();
        customer.setName("AAA");
        customer.setPhone(9999999999L);

        Order order1 = new Order();
        order1.setOrderId(101L);
        order1.setDatePurchased(LocalDate.now());
        order1.setOrderStatus(OrderStatus.ORDERED);
        order1 = orderService.saveOrder(order1, customer);

        Order order2 = new Order();
        order2.setOrderId(102L);
        order2.setDatePurchased(LocalDate.now());
        order2.setOrderStatus(OrderStatus.DELIVERED);

        order2 = orderService.saveOrder(order2, customer);

        System.out.println("Order saved successfully !!!");


//---------------------------------------------------------------------------------------------------------------

    }
}
