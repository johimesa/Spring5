package com.injection;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.injection.attribute.Coche;
import com.injection.attribute.Motor;

@SpringBootApplication
public class DependencyInjectionAttributeApplication {

	public static void main(String[] args) {
		//SpringApplication.run(DependencyInjectionAttributeApplication.class, args);

		Motor motor = new Motor("XL1", 1981);

		Coche coche = new Coche("VW", 1986, motor);

		System.out.println(coche);

	}

}
