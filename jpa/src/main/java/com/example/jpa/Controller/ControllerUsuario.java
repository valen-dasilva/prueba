package com.example.jpa.Controller;

import com.example.jpa.Model.Itinerario;
import com.example.jpa.Model.Usuario;
import com.example.jpa.Service.ServiceUsuario;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api")
public class ControllerUsuario {

    private final ServiceUsuario serviceUsuario;

    public ControllerUsuario(ServiceUsuario serviceUsuario){
        this.serviceUsuario = serviceUsuario;
    }

    @PostMapping("/usuarios")
    public Usuario crearUsuario(@RequestBody Usuario usuario) {
        return serviceUsuario.crearUsuario(usuario);
    }

    @DeleteMapping("/usuarios")
    public void eliminarUsuario(@RequestParam Integer idUsuario) {
        serviceUsuario.eliminarUsuario(idUsuario);
    }


}
