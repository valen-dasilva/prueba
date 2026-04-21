package com.example.jpa.dto;

import com.example.jpa.Model.Itinerario;
import com.example.jpa.dto.ItemItinerarioDTO;

import java.util.Date;
import java.util.List;

public record ItinerarioDTO(
        Integer id,
        String titulo,
        String destino,
        String descripcion,
        boolean esPublico,
        Date fechaCreacion,
        Date fechaInicioViaje,
        Date fechaFinViaje,
        List<ItemItinerarioDTO> items
) {
    public static ItinerarioDTO from(Itinerario itinerario) {
        return new ItinerarioDTO(
                itinerario.getId_itinerario(),
                itinerario.getTitulo(),
                itinerario.getDestino(),
                itinerario.getDescripcion(),
                itinerario.isEsPublico(),
                itinerario.getFechaCreacion(),
                itinerario.getFechaInicioViaje(),
                itinerario.getFechaFinViaje(),
                // Convierte cada ItemItinerario en ItemItinerarioDTO
                itinerario.getItemItinerarios() == null ? List.of() :
                        itinerario.getItemItinerarios()
                                .stream()
                                .map(ItemItinerarioDTO::from)
                                .toList()
        );
    }
}