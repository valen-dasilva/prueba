package com.example.jpa.Service;

import com.example.jpa.Model.Itinerario;
import com.example.jpa.Repositorios.RepositorioItinerario;
import com.example.jpa.Repositorios.RepositorioUsuario;
import com.example.jpa.dto.ItinerarioDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ServiceComunidad {

    private final RepositorioItinerario repositoryItinerario;
    private final RepositorioUsuario repositoryUsuario;

    public ServiceComunidad(RepositorioItinerario repositoryItinerario,
                            RepositorioUsuario repositoryUsuario) {
        this.repositoryItinerario = repositoryItinerario;
        this.repositoryUsuario = repositoryUsuario;
    }

    @Transactional(readOnly = true)
    public Set<ItinerarioDTO> listarPublicaciones() {
        return repositoryItinerario.findByEsPublicoTrue()
                .stream()
                .map(ItinerarioDTO::from)
                .collect(Collectors.toSet());
    }

    @Transactional(readOnly = true)
    public Set<ItinerarioDTO> obtenerRanking() {
        return repositoryItinerario.rankingPublicaciones()
                .stream()
                .map(ItinerarioDTO::from)
                .collect(Collectors.toSet());
    }

    @Transactional
    public void publicarItinerario(Integer idItinerario, Integer idUsuario) {
        Itinerario itinerario = repositoryItinerario.findById(idItinerario)
                .orElseThrow(() -> new RuntimeException("Itinerario no encontrado"));

        // Validación: solo el creador puede publicar
        if (!itinerario.getCreador().getId().equals(idUsuario)) {
            throw new RuntimeException("Solo el creador puede publicar este itinerario");
        }

        itinerario.setEsPublico(true);
        repositoryItinerario.save(itinerario);
    }

    @Transactional
    public void eliminarPublicacion(Integer idItinerario, Integer idUsuario) {
        Itinerario itinerario = repositoryItinerario.findById(idItinerario)
                .orElseThrow(() -> new RuntimeException("Itinerario no encontrado"));

        // Validación: solo el creador puede despublicar
        if (!itinerario.getCreador().getId().equals(idUsuario)) {
            throw new RuntimeException("Solo el creador puede despublicar este itinerario");
        }

        // "Eliminar publicación" = despublicar. NO borramos el itinerario.
        itinerario.setEsPublico(false);
        repositoryItinerario.save(itinerario);
    }

    @Transactional(readOnly = true)
    public Itinerario obtenerPublicacionPorId(Integer idItinerario) {
        Itinerario itinerario = repositoryItinerario.findById(idItinerario)
                .orElseThrow(() -> new RuntimeException("Publicación no encontrada"));

        if (!itinerario.isEsPublico()) {
            throw new RuntimeException("Este itinerario no está publicado");
        }
        return itinerario;
    }
}