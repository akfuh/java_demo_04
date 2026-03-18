package com.demo.demo.circular.constructor;


import org.springframework.stereotype.Component;

//comment out Component when not demo this part.
//@Component
public class XService {
    private final YService yService;
    public XService(YService yService){
        this.yService = yService;
        System.out.println("XService constructor");
    }
}
