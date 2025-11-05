package com.example.greeting.consumer;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import com.example.greeting.GreetingService;

@Component(immediate = true)
public class GreetingUser {
    private GreetingService greetingService;

    @Reference
    public void setGreetingService(GreetingService svc) {
        this.greetingService = svc;
        System.out.println("GreetingUser: Servicio inyectado → " + svc.greet("Nicolás"));
    }

    public void unsetGreetingService(GreetingService svc) {
        System.out.println("GreetingUser: Servicio eliminado");
        this.greetingService = null;
    }

    public String getCurrentGreeting(String name) {
        return greetingService != null ? greetingService.greet(name) : "Service not available";
    }
}
