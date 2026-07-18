package com.arun.ex1.Beans;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component()
public class Vehicle {
    String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @PostConstruct
    public void Intialize(){
        this.setName("Audi");
    }
}
