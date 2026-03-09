package com.sistema.gritfitprueba;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GritFitPruebaApplication {

    public static void main(String[] args) {
        // Imprimimos la variable para ver si llega algo o está null/vacía
        System.out.println("DEBUG - Password: " + System.getenv("DB_PASSWORD"));
      /*  System.out.println("DEBUG - Versión de Flyway detectada: " + Flyway.class.getImplementationVersion());*/
        SpringApplication.run(GritFitPruebaApplication.class, args);
    }

}
