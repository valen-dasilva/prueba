package com.example.jpa.Controller;

import com.example.jpa.Model.Itinerario;
import com.example.jpa.Model.Usuario;
import com.example.jpa.Service.ServiceItinerario;
import com.example.jpa.Service.ServiceUsuario;
import com.example.jpa.dto.ItinerarioDTO;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api")
public class ControllerItinerario {

    private final ServiceItinerario serviceItinerario;

    public ControllerItinerario(ServiceItinerario serviceItinerario){
        this.serviceItinerario = serviceItinerario;
    }

    @PostMapping("/crear/itinerario")
    public ItinerarioDTO crearItinerario(@RequestBody Itinerario itinerario) {
        return serviceItinerario.crearItinerario(itinerario);
    }

//    @PostMapping("/agregar/itinerario")
//    public Usuario agregarItinerario(
//            @RequestParam Integer idUsuario,
//            @RequestParam Integer idItinerario) {
//
//        return serviceItinerario.agregarItinerarioAUsuario(idUsuario, idItinerario);
//    }

    @GetMapping("/itinerarios")
    public Set<ItinerarioDTO> getItinerariosDeUsuario(@RequestParam Integer id_usuario) {

        return serviceItinerario.obtenerItinerariosPorUsuario(id_usuario);
    }

    @GetMapping("/itinerarios/favoritos")
    public Set<ItinerarioDTO> getItinerariosFavoritos(@RequestParam Integer id_usuario){
        return serviceItinerario.getItinerariosFavoritos(id_usuario);
    }
}
