package com.demo.demo.circular.setter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//comment out Component when not demo this part.
//@Component
public class AService {
    private BService bService;
    public AService(){
        System.out.println("AService constructor");
    }

    @Autowired
    public void setBService(BService bService){
        System.out.println("AService setter injection");
        this.bService = bService;
    }

    public void test(){
        System.out.println("AService.test()");
    }
}
