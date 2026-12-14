package com.example.screnn_soud_musij;

import com.example.screnn_soud_musij.principal.Principal;
import com.example.screnn_soud_musij.repository.ArtistaRepository;
import com.example.screnn_soud_musij.repository.MusicasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScrennSoudMusijApplication implements CommandLineRunner {

	@Autowired
	private ArtistaRepository repositorio;

	@Autowired
	private MusicasRepository repository;

	public static void main(String[] args) {
		SpringApplication.run(ScrennSoudMusijApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Principal principal = new Principal(repositorio, repository);
		principal.exibeMenu();



	}
}
