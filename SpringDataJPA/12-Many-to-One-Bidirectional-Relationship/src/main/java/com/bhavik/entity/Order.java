package com.bhavik.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "orders")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Order {

    @Id
    //@SequenceGenerator(name="orderIdGen", sequenceName = "order_seq", allocationSize=1)
    //@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "orderIdGen")
    private Long orderId;

    private LocalDate datePurchased;

    @Enumerated(EnumType.STRING)
    @Column(name="status")
    private OrderStatus orderStatus;

    @ManyToOne(cascade = CascadeType.ALL)// fetch=FetchType.EAGER (default)
    @JoinColumn(name = "cust_id")
    private Customer customer;
}
