package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities;

import org.hibernate.validator.constraints.Length;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity(name = "usuarios") // Nome da tabela no banco: "usuarios"
public class User {

	@Id // Chave primária
	@GeneratedValue(strategy = GenerationType.AUTO) // ID gerado automaticamente
	private Integer id;

	@NotBlank(message = "O nome do usuário não pode ser vazio.") // Campo obrigatório
	private String name;

	@NotBlank(message = "O gênero do usuário não pode ser vazio.")
	@Length(max = 1, message = "Genero deve ter apenas 1 caracter.") // Máximo de 1 caractere
	private String gender;

	@NotBlank(message = "O email do usuário não pode ser vazio.")
	@Email(message = "Endereço de email inválido.") // Valida formato de email
	@Column(unique = true) // Email único no banco
	private String email;

	private String password;

	@OneToOne(optional = false) // Um usuário tem um endereço (1 para 1)
	@Valid // Valida os campos do endereço também
	private Address address;

	public User() {
		this.address = new Address();
	}

	public User(Integer id) {
		this.id = id;
		setName("");
		setGender("");
		setEmail("");
		setPassword("");
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getGender() { return gender; }
	public void setGender(String gender) { this.gender = gender; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public String getPassword() { return password; }
	public void setPassword(String password) { this.password = password; }
	public Address getAddress() { return address; }
	public void setAddress(Address address) { this.address = address; }
}
