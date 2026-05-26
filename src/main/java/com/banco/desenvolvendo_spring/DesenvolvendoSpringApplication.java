package com.banco.desenvolvendo_spring;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.banco.desenvolvendo_spring.infrastructure.entity.Usuario;
import com.banco.desenvolvendo_spring.infrastructure.repository.UsuarioRepository;

@SpringBootApplication
public class DesenvolvendoSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(DesenvolvendoSpringApplication.class, args);
	}

	@Bean
	CommandLineRunner run(com.banco.desenvolvendo_spring.infrastructure.entity.repository.UsuarioRepository repository) {
		return args -> {

			Usuario usuario = new Usuario();

			usuario.setNome("André Bottari");
			usuario.setEmail("andre@email.com");
			usuario.setSenha("123456");

			repository.save(usuario);

			System.out.println("Usuário salvo!");
		};
	}
}