package com.example.jpa.Repositorios;

import com.example.jpa.Model.Actividad;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioActividad extends JpaRepository <Actividad, Integer> {
}
