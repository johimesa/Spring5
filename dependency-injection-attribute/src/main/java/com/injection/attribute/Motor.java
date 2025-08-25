package com.injection.attribute;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Etiquetamos con el stereotype @Component a la clase
 */
@Component
public class Motor {
    
    private String marca;
    @Value("1982")
    private Integer modelo;

    public Motor() {}

    public Motor(String marca, Integer modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    @Value("XL1")
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public Integer getModelo() {
        return modelo;
    }
    public void setModelo(Integer modelo) {
        this.modelo = modelo;
    }

    @Override
    public String toString() {
        return "Motor [marca=" + marca + ", modelo=" + modelo + "]";
    }
}
