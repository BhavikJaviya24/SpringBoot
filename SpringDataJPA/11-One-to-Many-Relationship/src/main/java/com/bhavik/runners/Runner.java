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
        customer.setName("AAA");
        customer.setPhone(9999999999L);

//        Order order1 = new Order();
//        order1.setDatePurchased(LocalDate.now());
//        order1.setOrderStatus(OrderStatus.ORDERED);
//
//        Order order2 = new Order();
//        order2.setDatePurchased(LocalDate.now());
//        order2.setOrderStatus(OrderStatus.DELIVERED);

        customer.setOrders(List.of(
                Order.builder().datePurchased(LocalDate.now()).orderStatus(OrderStatus.ORDERED).build(),
                Order.builder().datePurchased(LocalDate.now()).orderStatus(OrderStatus.DELIVERED).build()));

        customer = customerService.saveCustomer(customer);
        System.out.println("Customer saved with id: " + customer.getId());

         */
//---------------------------------------------------------------------------------------------------------------
        /*
        Customer customer = customerService.findCustomerById(2L);
        System.out.println("Customer :: " + customer.getId() + " || " + customer.getName() + " || " + customer.getPhone());
        */
//---------------------------------------------------------------------------------------------------------------
        /* save only customer
        Customer customer = new Customer();
        customer.setName("BBB");
        customer.setPhone(8888888888L);
        System.out.println(customerService.saveCustomer(customer));
        */
//--------------------------------------------------------------------------------------------------------------
        /*
        Customer customer = customerService.findCustomerById(4L);
        customer.setOrders(List.of(
                Order.builder().datePurchased(LocalDate.now()).orderStatus(OrderStatus.ORDERED).build()
        ));
        System.out.println(customer);
        */
//-----------------------------------------------------------------------------------------------------------
        //customerService.deleteCustomerById(3L);


        //-------------------------------------------------------------------------------------------------------------------------
        
        Order order = orderService.fetchOrderById(103L);
        order.setOrderStatus(OrderStatus.PROCESSED);
        System.out.println(order);

    }
}
