package com.casino.juegos.controlador;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.casino.juegos.entidad.Videojuego;
import com.casino.juegos.servicio.VideojuegoServicio;

import jakarta.validation.Valid;

@Controller
public class VideojuegoController {

    private final VideojuegoServicio servicio;

    // Inyección por constructor del servicio
    public VideojuegoController(VideojuegoServicio servicio) {
        this.servicio = servicio;
    }

    /**
     * Rutas:
     * GET  /videojuego (listar)
     * GET  /videojuego/nuevo (formulario alta)
     * POST /videojuego (guardar/actualizar)
     * GET  /videojuego/{id}/editar (formulario editar)
     * GET  /videojuego/{id}/eliminar (borrar)
     */

    // Listar todos los videojuegos
    @GetMapping("/videojuego")
    public String listado(Model model) {
        List<Videojuego> videojuegos = servicio.obtenerVideojuegos();
        model.addAttribute("listaVideojuegos", videojuegos);
        return "lista-videojuegos"; // Nombre del archivo HTML en templates
    }

    // Formulario de alta para un nuevo juego
    @GetMapping("/videojuego/nuevo")
    public String formularioAlta(Model model) {
        model.addAttribute("videojuego", new Videojuego());
        return "formulario-videojuego"; // Nombre del archivo HTML
    }

    // Crear o Actualizar videojuego (Procesa el formulario)
    @PostMapping("/videojuego")
    public String guardarVideojuego(@Valid Videojuego videojuego, BindingResult bindingResult) {
        
        // Si hay errores de validación (nombre vacío, precio negativo, etc.)
        if (bindingResult.hasErrors()) {
            return "formulario-videojuego";
        }

        if (videojuego.getId() == null) {
            // Si el ID es nulo, es una creación nueva
            servicio.agregarVideojuego(videojuego);
        } else {
            // Si tiene ID, es una actualización de uno existente
            servicio.actualizarVideojuego(videojuego);
        }

        // Redirección para evitar duplicados al refrescar (Patrón PRG)
        return "redirect:/videojuego";
    }

    // Mostrar formulario para editar
    @GetMapping("/videojuego/{id}/editar")
    public String mostrarFormEditar(@PathVariable int id, Model model) {
        Videojuego videojuego = servicio.obtenerVideojuegoPorId(id);
        model.addAttribute("videojuego", videojuego);
        return "formulario-videojuego"; // Reutilizamos el mismo formulario
    }

    // Eliminar videojuego
    @GetMapping("/videojuego/{id}/eliminar")
    public String eliminarVideojuego(@PathVariable int id) {
        servicio.eliminarVideojuego(id);
        return "redirect:/videojuego";
    }
}