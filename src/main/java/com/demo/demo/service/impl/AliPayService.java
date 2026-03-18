package com.demo.demo.service.impl;


import com.demo.demo.service.PaymentService;
import org.springframework.stereotype.Service;


//@Primary
// another way to resolve ambiguity is to implement aliPayService by default
@Service("aliPayService")
public class AliPayService implements PaymentService {
    public AliPayService(){
        System.out.println("AliPayService created. ");

    }

    @Override
    public void pay(){
        System.out.println("AliPay payment executed.");
    }



}
