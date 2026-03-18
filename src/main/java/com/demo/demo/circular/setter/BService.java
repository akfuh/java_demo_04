package com.demo.demo.circular.setter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//comment out Component when not demo this part.
//@Component
public class BService {
    private AService aService;

    public BService(){
        System.out.println("BService constructor");
    }

    @Autowired
    public void setAService(AService aService){
        System.out.println("BService setter injection");
        this.aService = aService;
    }

    public void test(){
        System.out.println("BService.test()");
    }


}
