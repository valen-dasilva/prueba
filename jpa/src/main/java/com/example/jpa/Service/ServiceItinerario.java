package com.example.jpa.Service;

import com.example.jpa.Model.Itinerario;
import com.example.jpa.Model.Usuario;
import com.example.jpa.Repositorios.RepositorioItinerario;
import com.example.jpa.Repositorios.RepositorioUsuario;
import com.example.jpa.dto.ItinerarioDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ServiceItinerario {

    private final RepositorioUsuario repositorioUsuario;
    private final RepositorioItinerario repositorioItinerario;

    public ServiceItinerario(RepositorioUsuario repositorioUsuario,
                          RepositorioItinerario itinerarioRepository) {
        this.repositorioUsuario = repositorioUsuario;
        this.repositorioItinerario = itinerarioRepository;
    }


    public ItinerarioDTO crearItinerario(Itinerario itinerario) {
        Itinerario itinerario1 = repositorioItinerario.save(itinerario);
        return ItinerarioDTO.from(itinerario1);
    }

//    public Usuario agregarItinerarioAUsuario(Integer idUsuario, Integer idItinerario) {
//
//        Usuario usuario = repositorioUsuario.findById(idUsuario)
//                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
//
//        Itinerario itinerario = repositorioItinerario.findById(idItinerario)
//                .orElseThrow(() -> new RuntimeException("Itinerario no encontrado"));
//
//        usuario.agregarItinerario(itinerario);
//
//        return repositorioUsuario.save(usuario);
//    }

    public Set<ItinerarioDTO> obtenerItinerariosPorUsuario(Integer idUsuario) {

        Usuario usuario = repositorioUsuario.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return usuario.getMis_itinerarios()
                .stream()
                .map(ItinerarioDTO::from)
                .collect(Collectors.toSet());
    }

    public Set<ItinerarioDTO> getItinerariosFavoritos(Integer id_usuario){
        Usuario usuario = repositorioUsuario.findById(id_usuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado."));
        return usuario.getFavoritos()
                .stream()
                .map(ItinerarioDTO::from)
                .collect(Collectors.toSet());
    }
}