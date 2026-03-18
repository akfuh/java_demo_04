package com.demo.demo.service.impl;

import com.demo.demo.service.PaymentService;
import org.springframework.stereotype.Service;

@Service("wechatPayService")
public class WechatPayService implements PaymentService {
    public WechatPayService(){
        System.out.println("WechatPayService created.");
    }

    @Override
    public void pay(){
        System.out.println("WechatPaymentService executed.");

    }


}
