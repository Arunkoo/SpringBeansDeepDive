package com.arun.ex1;
import com.arun.ex1.Beans.Car;
import com.arun.ex1.Beans.Engine;
import com.arun.ex1.Beans.Person;
import com.arun.ex1.Beans.Vehicle;
import com.arun.ex1.Config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DeepDiveBeans1 {
    public static void main(String[] args){
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var vh = context.getBean(Vehicle.class);
        var per = context.getBean(Person.class);
        var car = context.getBean(Car.class);
        var eng = context.getBean(Engine.class);

        System.out.println("Person name is" + per.getName());
        System.out.println("Vehicle is: " + vh.getName());
        System.out.println("Vehicle owned by a "+ per.getName() + " is " + per.getVehicle());
        System.out.println("Car name is" + car.getName());
        System.out.println("Engine name is: " + eng.getName());
        System.out.println("Engine owned by a "+ car.getName() + " is " + car.getEngine());
        context.close();
    }
}
