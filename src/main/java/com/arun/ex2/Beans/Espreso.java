package com.arun.ex2.Beans;
import org.springframework.stereotype.Component;

@Component
public class Espreso implements Coffee{
    @Override
    public String makeCoffee() {
        return "Espreso Coffee";
    }
}
