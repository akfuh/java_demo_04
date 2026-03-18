package com.demo.demo.circular.constructor;


import org.springframework.stereotype.Component;

//comment out Component when not demo this part.
//@Component
public class YService {
    private final XService xService;
    public YService(XService xService){
        this.xService = xService;
        System.out.println("YService constructor");
    }
}
