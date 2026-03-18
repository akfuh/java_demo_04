package com.demo.demo.factory;

import com.demo.demo.service.PaymentService;
import com.demo.demo.service.impl.AliPayService;

public class AliPayFactory implements PaymentFactory{
    @Override
    public PaymentService create(){
        return new AliPayService();
    }
}
