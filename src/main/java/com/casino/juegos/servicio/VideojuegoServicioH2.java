package com.casino.juegos.servicio;

import java.util.List;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.casino.juegos.entidad.Videojuego;
import com.casino.juegos.repositorio.VideojuegoRepositorio;

@Primary
@Service
public class VideojuegoServicioH2 implements VideojuegoServicio {

    // Inyección por constructor (la mejor práctica)
    private final VideojuegoRepositorio repositorio;
    
    public VideojuegoServicioH2(VideojuegoRepositorio repositorio) {
        this.repositorio = repositorio;
    }
    
    @Override
    public List<Videojuego> obtenerVideojuegos() {
        return repositorio.findAll();       
    }

    @Override
    public Videojuego obtenerVideojuegoPorId(int id) {
        // Usamos findById().orElse(null) porque es más seguro que getReferenceById
        return repositorio.findById(id).orElse(null);
    }

    @Override
    public void agregarVideojuego(Videojuego videojuego) {
        repositorio.save(videojuego);
    }

    @Override
    public void actualizarVideojuego(Videojuego videojuego) {
        // Solo actualizamos si el ID ya existe en la base de datos
        if (repositorio.existsById(videojuego.getId())) {
            repositorio.save(videojuego);
        }       
    }

    @Override
    public void eliminarVideojuego(int id) {
        repositorio.deleteById(id);     
    }
}