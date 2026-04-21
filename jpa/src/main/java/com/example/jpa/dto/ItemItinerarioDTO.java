package com.example.jpa.dto;

import com.example.jpa.Model.ItemItinerario;

public record ItemItinerarioDTO(
        ActividadDTO actividad
) {
    public static ItemItinerarioDTO from(ItemItinerario item) {
        if (item == null) return null;
        return new ItemItinerarioDTO(
                ActividadDTO.from(item.getActividad())
        );
    }
}