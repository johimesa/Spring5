package com.injection;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.injection.attribute.Coche;

@SpringBootApplication
public class DependencyInjectionAttributeApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(DependencyInjectionAttributeApplication.class, args);

		Coche coche = context.getBean(Coche.class);

		System.out.println(coche);
	}

}
