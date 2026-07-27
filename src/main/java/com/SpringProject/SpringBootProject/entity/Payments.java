package com.SpringProject.SpringBootProject.entity;

import jakarta.persistence.*;
import jakarta.persistence.criteria.Order;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

@Entity
@Table(name = "Payment")
public class Payments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long payment_id;
    @OneToOne(mappedBy = "payment")
    private User user;
    @OneToOne(mappedBy = "payment")
    private Orders order;
    @Column(name = "amount")
    private int amount;
    @Column(name = "payment_date")
    private LocalDate payment_date;
    public Payments(){

    }

    public Payments(User user, Orders order, int amount, LocalDate payment_date) {
        this.user = user;
        this.order = order;
        this.amount = amount;
        this.payment_date = payment_date;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Orders getOrder() {
        return order;
    }

    public void setOrder(Orders order) {
        this.order = order;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public LocalDate getPayment_date() {
        return payment_date;
    }

    public void setPayment_date(LocalDate payment_date) {
        this.payment_date = payment_date;
    }
}
