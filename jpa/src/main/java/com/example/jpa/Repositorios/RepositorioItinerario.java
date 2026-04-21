package com.example.jpa.Repositorios;

import com.example.jpa.Model.Itinerario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Set;

public interface RepositorioItinerario extends JpaRepository<Itinerario, Integer> {

    // Lista todos los itinerarios marcados como públicos
    Set<Itinerario> findByEsPublicoTrue();

    // Ranking: publicaciones ordenadas por cantidad de veces favoriteadas (desc)
    @Query("""
        SELECT i FROM Itinerario i
        LEFT JOIN i.usuariosQueLoFavoritearon u
        WHERE i.esPublico = true
        GROUP BY i.id
        ORDER BY COUNT(u) DESC
    """)
    Set<Itinerario> rankingPublicaciones();
}
