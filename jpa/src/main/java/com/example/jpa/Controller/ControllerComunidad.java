package com.example.jpa.Controller;

import com.example.jpa.Model.Itinerario;
import com.example.jpa.Service.ServiceComunidad;
import com.example.jpa.dto.ItinerarioDTO;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/comunidad")
public class ControllerComunidad {

    private final ServiceComunidad serviceComunidad;

    public ControllerComunidad(ServiceComunidad serviceComunidad) {
        this.serviceComunidad = serviceComunidad;
    }

    // GET /api/comunidad/publicaciones
    @GetMapping("/publicaciones")
    public Set<ItinerarioDTO> listarPublicaciones() {
        return serviceComunidad.listarPublicaciones();
    }

    // GET /api/comunidad/ranking
    @GetMapping("/ranking")
    public Set<ItinerarioDTO> obtenerRanking() {
        return serviceComunidad.obtenerRanking();
    }

    // POST /api/comunidad/publicar/{idItinerario}/{idUsuario}
    @PostMapping("/publicar/{idItinerario}/{idUsuario}")
    public void publicarItinerario(
            @PathVariable Integer idItinerario,
            @PathVariable Integer idUsuario) {
        serviceComunidad.publicarItinerario(idItinerario, idUsuario);
    }

    // DELETE /api/comunidad/publicaciones/{idItinerario}/{idUsuario}
    @DeleteMapping("/publicaciones/{idItinerario}/{idUsuario}")
    public void eliminarPublicacion(
            @PathVariable Integer idItinerario,
            @PathVariable Integer idUsuario) {
        serviceComunidad.eliminarPublicacion(idItinerario, idUsuario);
    }

    // GET /api/comunidad/publicaciones/{idItinerario}
    @GetMapping("/publicaciones/{idItinerario}")
    public Itinerario obtenerPublicacionPorId(@PathVariable Integer idItinerario) {
        return serviceComunidad.obtenerPublicacionPorId(idItinerario);
    }
}