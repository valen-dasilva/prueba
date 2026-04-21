package com.example.jpa.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Itinerario {

    @Id
    @GeneratedValue
    private Integer id_itinerario;

    private String descripcion;

    private boolean esPublico;

    private Date fechaCreacion;

    private Date fechaInicioViaje;

    private Date fechaFinViaje;

    private String titulo;

    @OneToMany( mappedBy = "itinerario", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("fecha ASC, hora ASC")
    private List<ItemItinerario> itemItinerarios;

    private String destino;

    @ManyToMany(mappedBy = "favoritos")
    private Set<Usuario> usuariosQueLoFavoritearon = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "creador_id")
    private Usuario creador;


    public Integer getId_itinerario() {
        return id_itinerario;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean isEsPublico() {
        return esPublico;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public Date getFechaInicioViaje() {
        return fechaInicioViaje;
    }

    public Date getFechaFinViaje() {
        return fechaFinViaje;
    }

    public String getTitulo() {
        return titulo;
    }

    public List<ItemItinerario> getItemItinerarios() {
        return itemItinerarios;
    }

    public String getDestino() {
        return destino;
    }

    public Set<Usuario> getUsuariosQueLoFavoritearon() {
        return usuariosQueLoFavoritearon;
    }

    public Usuario getCreador() {
        return creador;
    }

    public void setEsPublico(boolean esPublico) {
        this.esPublico = esPublico;
    }
}
