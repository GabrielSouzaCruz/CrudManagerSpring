package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities;

import org.hibernate.validator.constraints.Length;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity // Marca como entidade JPA
@Table(name = "technicians") // Nome da tabela no banco
public class Technician {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @NotBlank(message = "O nome do técnico não pode ser vazio.")
    private String name;

    @NotBlank(message = "O e-mail não pode ser vazio.")
    @Email(message = "Endereço de e-mail inválido.")
    private String email;

    @NotBlank(message = "A especialidade do técnico não pode ser vazia.")
    private String specialty;

    @NotBlank(message = "O gênero do técnico não pode ser vazio.")
    @Length(max = 1, message = "Gênero deve ter apenas 1 caracter.")
    private String gender;

    private String phone;

    @OneToOne(optional = false) // Um técnico tem um endereço (1 para 1)
    @Valid
    private Address address;

    public Technician() {
        this.address = new Address();
    }

    public Technician(Integer id) {
        this.id = id;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
}
