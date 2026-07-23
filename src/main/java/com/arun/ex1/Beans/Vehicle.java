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

    @Override
    public String toString() {
        return "Vehicle{" +
                "name='" + name + '\'' +
                '}';
    }
}
