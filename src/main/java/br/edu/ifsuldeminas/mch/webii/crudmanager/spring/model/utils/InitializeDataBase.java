package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Address;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.User;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.AdrressRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.UserRepository;

@Component // Marca como componente Spring
public class InitializeDataBase implements CommandLineRunner { // Executa na inicialização

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private AdrressRepository adrressRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override // Método executado quando a aplicação sobe
	public void run(String... args) throws Exception {
		if (userRepository.count() > 0) {
			return;
		}

		Address aEmerson = new Address();
		aEmerson.setPlace("Rua emerson");
		aEmerson.setNumber("10");
		aEmerson.setZipCode("130000");
		adrressRepository.save(aEmerson);

		Address aLuiza = new Address();
		aLuiza.setPlace("Rua luiza");
		aLuiza.setNumber("11");
		aLuiza.setZipCode("131000");
		adrressRepository.save(aLuiza);

		Address aAna = new Address();
		aAna.setPlace("Rua ana");
		aAna.setNumber("12");
		aAna.setZipCode("132000");
		adrressRepository.save(aAna);

		adrressRepository.flush();

		User emerson = new User();
		emerson.setName("Emerson Carvalho");
		emerson.setGender("M");
		emerson.setEmail("emerson@mail.com");
		emerson.setPassword(passwordEncoder.encode("123"));
		emerson.setAddress(aEmerson);

		User luiza = new User();
		luiza.setName("Luiza Carvalho");
		luiza.setGender("F");
		luiza.setEmail("lu@mail.com");
		luiza.setPassword(passwordEncoder.encode("123"));
		luiza.setAddress(aLuiza);

		User ana = new User();
		ana.setName("Ana Carvalho");
		ana.setGender("F");
		ana.setEmail("ana@mail.com");
		ana.setPassword(passwordEncoder.encode("123"));
		ana.setAddress(aAna);

		userRepository.save(emerson);
		userRepository.save(luiza);
		userRepository.save(ana);
	}
}
