package com.casino.juegos.datos;

import org.springframework.stereotype.Component;
import com.casino.juegos.entidad.Videojuego;
import com.casino.juegos.servicio.VideojuegoServicio;
import com.github.javafaker.Faker;

import jakarta.annotation.PostConstruct;

@Component
public class IniciarDatos {

    private final int TOTAL_PRUEBAS = 15;
    private final VideojuegoServicio videojuegoServicio;

    // Inyección por constructor
    public IniciarDatos(VideojuegoServicio videojuegoServicio) {
        this.videojuegoServicio = videojuegoServicio;
    }

    @PostConstruct
    public void init() {
        Faker faker = new Faker();
        System.out.println("######### GENERANDO DATOS DE PRUEBA: Videojuegos ###########");
        
        for (int i = 0; i < TOTAL_PRUEBAS; i++) {
            Videojuego v = new Videojuego();
            
            String nombreJuego = faker.app().name() + " " + faker.options().option("Saga", "Edition", "Remake", "Online");
            v.setNombre(nombreJuego);
            
            // Precio entre 9.99 y 79.99
            v.setPrecio(faker.number().randomDouble(2, 10, 80)); 
            
            // Stock entre 0 y 100
            v.setStock(faker.number().numberBetween(0, 100)); 
            
            // Género aleatorio realista
            String genero = faker.options().option("RPG", "Acción", "Aventura", "Deportes", "Estrategia");
            v.setDescripcion("Género: " + genero + ". Un juego increíble de " + faker.commerce().department()); 
            
            videojuegoServicio.agregarVideojuego(v);
        }
        System.out.println("######### FINALIZADA CARGA DE " + TOTAL_PRUEBAS + " VIDEOJUEGOS ###########");
    }
}