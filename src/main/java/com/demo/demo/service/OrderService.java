package com.demo.demo.service;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final PaymentService paymentService;

//    Spring uses `this` constructor
//    public OrderService(PaymentService paymentService){
//        this.paymentService = paymentService;
//        System.out.println("OrderService created.");
//
//    }
    public OrderService(@Qualifier("aliPayService") PaymentService paymentService){
        this.paymentService = paymentService;
        System.out.println("OrderService created.");

    }

    public void createOrder(){
        System.out.println("Order created.");
        paymentService.pay();
    }

}
