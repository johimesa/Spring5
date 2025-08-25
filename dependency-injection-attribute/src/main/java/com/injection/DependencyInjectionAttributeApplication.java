package com.injection;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.injection.qualifiers.Avion;
import com.injection.qualifiers.Pajaro;
import com.injection.qualifiers.Perro;

@SpringBootApplication
public class DependencyInjectionAttributeApplication {

	private static final Logger log = LoggerFactory.getLogger("DependencyInjectionAttributeApplication");

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(DependencyInjectionAttributeApplication.class, args);

		//Coche coche = context.getBean(Coche.class);
		Pajaro pajaro = context.getBean(Pajaro.class);
		Perro perro = context.getBean(Perro.class);
		Avion avion = context.getBean(Avion.class);

		log.info("Objecto pajaro {}", pajaro.getName());
		log.info("Objecto perro {}", perro.getName());
		log.info("Objeto avion {}", avion.getClass().getName());
		avion.volar();
	}

}
