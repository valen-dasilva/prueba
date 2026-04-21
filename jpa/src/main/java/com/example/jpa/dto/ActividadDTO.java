package com.example.jpa.dto;

import com.example.jpa.Model.Actividad;

public record ActividadDTO(
        String nombre,
        String descripcion,
        String ubicacion
) {
    // Método estático que convierte una Actividad en ActividadDTO
    public static ActividadDTO from(Actividad actividad) {
        if (actividad == null) return null;
        return new ActividadDTO(
                actividad.getNombre(),
                actividad.getDescripcion(),
                actividad.getUbicacion()
        );
    }
}