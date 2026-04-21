package com.example.jpa.Service;

import com.example.jpa.Model.Itinerario;
import com.example.jpa.Model.Usuario;
import com.example.jpa.Repositorios.RepositorioItinerario;
import com.example.jpa.Repositorios.RepositorioUsuario;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class ServiceUsuario {

    private final RepositorioUsuario repositorioUsuario;
    private final RepositorioItinerario repositorioItinerario;

    public ServiceUsuario(RepositorioUsuario repositorioUsuario,
                          RepositorioItinerario itinerarioRepository) {
        this.repositorioUsuario = repositorioUsuario;
        this.repositorioItinerario = itinerarioRepository;
    }

    public Usuario crearUsuario(Usuario usuario) {
        return repositorioUsuario.save(usuario);
    }

    public void eliminarUsuario(Integer idUsuario){
        repositorioUsuario.deleteById(idUsuario);
    }
}