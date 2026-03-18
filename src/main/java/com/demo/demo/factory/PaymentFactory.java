package com.demo.demo.factory;

import com.demo.demo.service.PaymentService;

public interface PaymentFactory {
    PaymentService create();
}
