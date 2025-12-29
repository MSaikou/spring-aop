package com.bahkade;

import com.bahkade.service.IMetier;
import com.bahkade.service.SecurityContext;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(value = {"com.bahkade"})
public class Main {
    public static void main(String[] args) {
        SecurityContext.authenticate("root","1234", new String[]{"USER"});
        ApplicationContext context = new AnnotationConfigApplicationContext(Main.class);
        IMetier metier = context.getBean(IMetier.class);
        metier.process();
        System.out.println("Compute value " + metier.compute());
    }
}