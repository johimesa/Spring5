package com.injection;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.injection.qualifiers.Animal;
import com.injection.qualifiers.Avion;
import com.injection.qualifiers.Nido;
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

		// cuando ya trabajas con una interfaz o clase abstracta, puede hacer más de 1 clase q las impl
		// Acá lo estamos llamando directo pero si se usa en un atributo va con
		// @Autowired @Qualifier("perro") private Animal animal;
		//Animal animal = context.getBean("pajaro", Animal.class);
		Animal animal = context.getBean("perro", Animal.class);
		log.info("Animal name={} - age={}", animal.getName(), animal.getAge());


		Nido nido = context.getBean(Nido.class);
		nido.imprimir();
	}

}
