package com.arun.ex1.Config;
import com.arun.ex1.Beans.Person;
import com.arun.ex1.Beans.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@Configuration
@ComponentScan(basePackages = {"com.arun.ex1.Beans"})
public class ProjectConfig {
    @Bean
    Vehicle vehicle(){
        Vehicle veh = new Vehicle();
        veh.setName("Toyota");
        return veh;
    }

    @Bean
    Person person(){
        Person per = new Person();
        per.setName("Jason Doe");
       per.setVehicle(vehicle());   // mannual wring of beans...
        return per;
    }
}
