package com.arun.ex2.Beans;
import org.springframework.stereotype.Component;

@Component
public class Cappucino implements Coffee {
    @Override
    public String makeCoffee(){
        return "Cappuccino Coffee";
    }
}
