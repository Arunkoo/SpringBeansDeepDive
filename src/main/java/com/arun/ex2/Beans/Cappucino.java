package com.arun.ex2.Beans;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Cappucino implements Coffee {
    @Override
    public String makeCoffee(){
        return "Cappuccino Coffee";
    }
}
