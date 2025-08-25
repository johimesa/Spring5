package com.injection.qualifiers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary //esto si no pongo @Qualifier("pajaro") donde llamo Animal, por default va a tomar a Pajaro
public class Pajaro extends Animal implements Volador {

    public Pajaro(@Value("Pájaro Ricky") String name, @Value("2") String age) {
        super(name, age);
    }

    private final Logger log = LoggerFactory.getLogger(Pajaro.class);

    @Override
    public void volar() {
        
        log.info("Soy un pájaro y estoy volando");
    }
    


}
