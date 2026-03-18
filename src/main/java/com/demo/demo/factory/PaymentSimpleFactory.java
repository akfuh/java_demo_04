package com.demo.demo.factory;

import com.demo.demo.service.PaymentService;
import com.demo.demo.service.impl.AliPayService;
import com.demo.demo.service.impl.WechatPayService;

public class PaymentSimpleFactory {
    public static PaymentService create(String type){
        if("ali".equalsIgnoreCase(type)){
            return new AliPayService();
        }else if("wechat".equalsIgnoreCase(type)){
            return new WechatPayService();
        }
        throw new RuntimeException("Unknown payment type");

    }
}
