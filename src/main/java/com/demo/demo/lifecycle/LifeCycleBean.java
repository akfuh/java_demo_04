package com.demo.demo.lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

//no Component for LifeCycle demo.
//@Component
public class LifeCycleBean implements InitializingBean, DisposableBean {
    public LifeCycleBean (){
        System.out.println("1. Constructor: bean instance created.");
    }

    public void setMessage(String message){
        System.out.println("2. setter injection: properties populated");
    }

    @PostConstruct
    public void postConstruct(){
        System.out.println("4. @PostConstruct called.");
    }

    @Override
    public void afterPropertiesSet(){
        System.out.println("5. InitializingBean.afterPropertiesSet called");
    }

    public void customInit(){
        System.out.println("6. custom init-method called");
    }

    @PreDestroy
    public void preDestroy(){
        System.out.println("9. @PreDestroy called");
    }

    @Override
    public void destroy(){
        System.out.println("10. DisposableBean.destroy called");
    }

    public void customDestroy(){
        System.out.println("11. custom destroy-method called");
    }

}
