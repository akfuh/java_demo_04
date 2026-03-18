package com.demo.demo.lifecycle;

import com.demo.demo.lifecycle.LifeCycleBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LifeCycleConfig {
    @Bean(initMethod = "customInit", destroyMethod="customDestroy")
    public LifeCycleBean lifeCycleBean(){
        LifeCycleBean bean = new LifeCycleBean();
        bean.setMessage("hello");
        return bean;
    }
}
