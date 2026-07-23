package com.arun.ex1;


import com.arun.ex1.Beans.Person;
import com.arun.ex1.Beans.Vehicle;
import com.arun.ex1.Config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DeepDiveBeans1 {
    public static void main(String[] args){
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var vh = context.getBean(Vehicle.class);
        var per = context.getBean(Person.class);
        System.out.println("Person name is" + per.getName());
        System.out.println("Vehicle is: " + vh.getName());
        System.out.println("Vehicle owned by a "+ per.getName() + " is " + per.getVehicle());
        context.close();
    }
}
