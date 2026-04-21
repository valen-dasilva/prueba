package com.example.jpa.Model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Usuario {

    @Id
    @GeneratedValue
    private Integer id;

    @Column(
            unique = true,
            nullable = false
    )
    private String gmail;

    @Column(
            nullable = false
    )
    private String nombre;

    @Column(
            nullable = false
    )
    private String password;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "creador")
    private Set<Itinerario> mis_itinerarios = new HashSet<>();


    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "favoritos",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "itinerario_id"))
    private Set<Itinerario> favoritos = new HashSet<>();



    public Set<Itinerario> getMis_itinerarios() {
        return mis_itinerarios;
    }

    public void agregarItinerario(Itinerario itinerario){
        this.mis_itinerarios.add(itinerario);
    }

    public Set<Itinerario> getFavoritos() {
        return favoritos;
    }

    public Integer getId() {
        return id;
    }

    public String getGmail() {
        return gmail;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPassword() {
        return password;
    }
}
