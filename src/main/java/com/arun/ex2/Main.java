package com.arun.ex2;

import com.arun.ex2.Beans.Coffee;
import com.arun.ex2.Beans.CoffeeShop;
import com.arun.ex2.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args){
        var ctx = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var coffeeShop = ctx.getBean(CoffeeShop.class);
        Coffee coffee = coffeeShop.getCoffee();
        System.out.println("Coffee type is: " + coffee.makeCoffee());
    }
}
