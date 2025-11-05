package com.example.greeting.impl;

import org.osgi.service.component.annotations.Component;

import com.example.greeting.GreetingService;

@Component(service = GreetingService.class, immediate = true)
public class GreetingImpl implements GreetingService {
    @Override
    public String greet(String who) {
        return "Hola, " + who + " (desde greeting-provider)";
    }
}