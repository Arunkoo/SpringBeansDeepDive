package com.arun.ex3;

import com.arun.ex3.Beans.UserSession;
import com.arun.ex3.Config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args){
        var ctx = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var session1 = ctx.getBean(UserSession.class);
        var session2 = ctx.getBean(UserSession.class);

        System.out.println("session1 hashcode" + session1.hashCode() + " session2 hashcode " +  session2.hashCode());
        System.out.println("session1 id: " + session1.getSessionId() + " session2 id " +  session2.getSessionId());

    }
}
