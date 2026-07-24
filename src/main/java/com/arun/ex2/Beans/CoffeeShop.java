package com.arun.ex2.Beans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CoffeeShop {
    private final Coffee coffee;

    public CoffeeShop(Coffee coffee){
        this.coffee = coffee;
    }

    public Coffee getCoffee() {
        return coffee;
    }
}
