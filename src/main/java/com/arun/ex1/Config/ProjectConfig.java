package com.arun.ex1.Config;

import com.arun.ex1.Beans.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectConfig {

    @Bean
    Vehicle vehicle1(){
        Vehicle v = new Vehicle();
        v.setName("Mustang");
        return v;
    }
}
