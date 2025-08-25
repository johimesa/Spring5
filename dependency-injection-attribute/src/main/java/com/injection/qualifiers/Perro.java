package com.injection.qualifiers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Perro extends Animal {

    public Perro(@Value("Tyson") String name, @Value("9") String age) {
        super(name, age);
    }
    
}
