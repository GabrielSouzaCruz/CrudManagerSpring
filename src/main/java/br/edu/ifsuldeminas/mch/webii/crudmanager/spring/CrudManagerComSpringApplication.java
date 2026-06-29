package br.edu.ifsuldeminas.mch.webii.crudmanager.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication // Configuração automática do Spring Boot (component scan + auto-configuration)
public class CrudManagerComSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudManagerComSpringApplication.class, args); // Inicia a aplicação
	}

}
