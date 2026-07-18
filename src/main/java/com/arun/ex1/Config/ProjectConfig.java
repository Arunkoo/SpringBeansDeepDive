package com.arun.ex1.Config;

import com.arun.ex1.Beans.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

@Configuration
public class ProjectConfig {

    @Bean(name = "Mustang")
    Vehicle vehicle1(){
        Vehicle v = new Vehicle();
        v.setName("Mustang");
        return v;
    }

    @Bean(value = "BMW")
    Vehicle vehicle2(){
        Vehicle v = new Vehicle();
        v.setName("BMW");
        return v;
    }

    @Bean("Ferrari")
    @Description("This is sports car")
    Vehicle vehicle3(){
        Vehicle v = new Vehicle();
        v.setName("Ferrari");
        return v;
    }
}
