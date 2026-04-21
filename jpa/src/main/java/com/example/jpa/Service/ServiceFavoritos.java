package com.example.jpa.Service;

import com.example.jpa.Model.Itinerario;
import com.example.jpa.Model.Usuario;
import com.example.jpa.Repositorios.RepositorioItinerario;
import com.example.jpa.Repositorios.RepositorioUsuario;
import com.example.jpa.dto.ItinerarioDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ServiceFavoritos {

    private final RepositorioUsuario repositoryUsuario;
    private final RepositorioItinerario repositoryItinerario;

    public ServiceFavoritos(RepositorioUsuario repositoryUsuario,
                            RepositorioItinerario repositoryItinerario) {
        this.repositoryUsuario = repositoryUsuario;
        this.repositoryItinerario = repositoryItinerario;
    }

    @Transactional
    public void agregarAFavoritos(Integer idUsuario, Integer idItinerario) {
        Usuario usuario = repositoryUsuario.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Itinerario itinerario = repositoryItinerario.findById(idItinerario)
                .orElseThrow(() -> new RuntimeException("Itinerario no encontrado"));

        usuario.getFavoritos().add(itinerario);
        repositoryUsuario.save(usuario);
    }

    @Transactional
    public void eliminarDeFavoritos(Integer idUsuario, Integer idItinerario) {
        Usuario usuario = repositoryUsuario.findByIdConFavoritos(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.getFavoritos().removeIf(it -> it.getId_itinerario().equals(idItinerario));
        repositoryUsuario.save(usuario);
    }

    @Transactional(readOnly = true)
    public Set<ItinerarioDTO> obtenerFavoritos(Integer idUsuario) {
        Usuario usuario = repositoryUsuario.findByIdConFavoritos(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return usuario.getFavoritos()
                .stream()
                .map(ItinerarioDTO::from)
                .collect(Collectors.toSet());
    }

    @Transactional(readOnly = true)
    public Itinerario descargarFavorito(Integer idUsuario, Integer idItinerario) {
        Usuario usuario = repositoryUsuario.findByIdConFavoritos(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return usuario.getFavoritos().stream()
                .filter(it -> it.getId_itinerario().equals(idItinerario))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("El itinerario no está en favoritos"));
    }
}