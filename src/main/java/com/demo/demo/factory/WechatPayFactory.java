package com.demo.demo.factory;

import com.demo.demo.service.PaymentService;
import com.demo.demo.service.impl.WechatPayService;

public class WechatPayFactory implements  PaymentFactory{
    @Override
    public PaymentService create(){
        return new WechatPayService();
    }
}
