package com.example.jpa.Repositorios;

import com.example.jpa.Model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface RepositorioUsuario extends JpaRepository<Usuario, Integer> {

    // Trae el usuario con sus favoritos ya cargados (evita LazyInitializationException)
    @Query("SELECT u FROM Usuario u LEFT JOIN FETCH u.favoritos WHERE u.id = :id")
    Optional<Usuario> findByIdConFavoritos(@Param("id") Integer id);
}
