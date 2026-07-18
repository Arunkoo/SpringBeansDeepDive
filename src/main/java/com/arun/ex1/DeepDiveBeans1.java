package com.arun.ex1;


import com.arun.ex1.Beans.Vehicle;
import com.arun.ex1.Config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DeepDiveBeans1 {
    public static void main(String[] args){
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var vh = context.getBean("Ferrari",Vehicle.class);
        System.out.println("Vehicle is: " + vh.getName());
    }
}
