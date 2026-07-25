package com.arun.ex3.Beans;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
//@Scope(BeanDefinition.SCOPE_SINGLETON)
public class UserSession {
    private String sessionId;

    public UserSession(){
        this.sessionId = UUID.randomUUID().toString();
    }

    public String getSessionId() {
        return sessionId;
    }
}
