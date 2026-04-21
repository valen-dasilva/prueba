package com.example.jpa;

import com.example.jpa.Model.Itinerario;
import com.example.jpa.Model.Usuario;
import com.example.jpa.Repositorios.RepositorioItinerario;
import com.example.jpa.Repositorios.RepositorioUsuario;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JpaApplication {

	public static void main(String[] args) {
		SpringApplication.run(JpaApplication.class, args);
	}

//	@Bean
//	public CommandLineRunner commandLineRunner(RepositorioUsuario repositorioUsuario,
//											   RepositorioItinerario repositorioItinerario){
//		return args -> {
//			Usuario usuario = new Usuario();
//			usuario.setGmail("test@gmail.com");
//			usuario.setNombre("Valentino");
//			usuario.setPassword("1234");
//
//			Usuario usuario2 = new Usuario();
//			usuario2.setGmail("test2@gmail.com");
//			usuario2.setNombre("Valentino");
//			usuario2.setPassword("1234");
//
//			Itinerario i1 = new Itinerario();
//			i1.setCantidad_dias(5);
//			i1.setDestino("Bariloche");
//
//			Itinerario i2 = new Itinerario();
//			i2.setCantidad_dias(3);
//			i2.setDestino("Mendoza");
//
//			usuario2.getItinerarios().add(i1);
//			usuario2.getItinerarios().add(i2);
//
//			repositorioUsuario.save(usuario);
//			repositorioUsuario.save(usuario2);
//			repositorioItinerario.save(i1);
//			repositorioItinerario.save(i2);
//		};
//	}

}
