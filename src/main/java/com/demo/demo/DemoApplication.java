package com.demo.demo;


import com.demo.demo.circular.setter.AService;
import com.demo.demo.factory.AliPayFactory;
import com.demo.demo.factory.PaymentFactory;
import com.demo.demo.factory.PaymentSimpleFactory;
import com.demo.demo.factory.WechatPayFactory;
import com.demo.demo.service.OrderService;
import com.demo.demo.service.PaymentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) throws Exception {
		ConfigurableApplicationContext context = SpringApplication.run(DemoApplication.class, args);
//		debug
//		System.out.println("contains lifeCycleBean = " + context.containsBean("lifeCycleBean"));
//		System.out.println("bean count = " + context.getBeanDefinitionCount());
//		Object bean = context.getBean("lifeCycleBean");
//		System.out.println("bean class = " + bean.getClass().getName());


//		order service
//		OrderService orderService = context.getBean(OrderService.class);
//		orderService.createOrder();

//		bean lifecycle
//		System.out.println("8. container is about to close");
//		context.close();
//	}

//		circular dependency
//		AService aService = context.getBean(AService.class);
//		aService.test();

//		reflection
//		Class<?> clazz = Class.forName("com.demo.demo.service.UserService");
//		Constructor<?> constructor = clazz.getDeclaredConstructor();
//		Object obj = constructor.newInstance();
//
//		Method method = clazz.getMethod("sayHello");
//		method.invoke(obj);


// simple factory
//		PaymentService p = PaymentSimpleFactory.create("ali");
//		p.pay();
//	}

//		factory method
		PaymentFactory factory = new WechatPayFactory();
		PaymentService p = factory.create();
		p.pay();
	}
}
