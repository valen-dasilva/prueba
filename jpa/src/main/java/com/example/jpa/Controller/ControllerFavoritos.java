package com.example.jpa.Controller;

import com.example.jpa.Model.Itinerario;
import com.example.jpa.Model.Usuario;
import com.example.jpa.Service.ServiceFavoritos;
import com.example.jpa.dto.ItinerarioDTO;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/favoritos")
public class ControllerFavoritos {

    private final ServiceFavoritos serviceFavoritos;

    public ControllerFavoritos(ServiceFavoritos serviceFavoritos) {
        this.serviceFavoritos = serviceFavoritos;
    }


    @PostMapping("/{idUsuario}/{idItinerario}")
    public void agregarAFavoritos(
            @PathVariable Integer idUsuario,
            @PathVariable Integer idItinerario) {
        serviceFavoritos.agregarAFavoritos(idUsuario, idItinerario);
    }

    // DELETE /api/favoritos/{idUsuario}/{idItinerario}
    @DeleteMapping("/{idUsuario}/{idItinerario}")
    public void eliminarDeFavoritos(
            @PathVariable Integer idUsuario,
            @PathVariable Integer idItinerario) {
        serviceFavoritos.eliminarDeFavoritos(idUsuario, idItinerario);
    }

    // GET /api/favoritos/{idUsuario}
    @GetMapping("/{idUsuario}")
    public Set<ItinerarioDTO> obtenerFavoritos(@PathVariable Integer idUsuario) {
        return serviceFavoritos.obtenerFavoritos(idUsuario);
    }

    // GET /api/favoritos/{idUsuario}/{idItinerario}/descargar
    @GetMapping("/{idUsuario}/{idItinerario}/descargar")
    public Itinerario descargarFavorito(
            @PathVariable Integer idUsuario,
            @PathVariable Integer idItinerario) {
        return serviceFavoritos.descargarFavorito(idUsuario, idItinerario);
    }
}