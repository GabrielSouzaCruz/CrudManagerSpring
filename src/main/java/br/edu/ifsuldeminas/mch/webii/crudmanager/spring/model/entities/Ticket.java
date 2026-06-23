package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @NotBlank(message = "O título do chamado não pode ser vazio.")
    private String title;

    @NotBlank(message = "A descrição do chamado não pode ser vazia.")
    private String description;

    @NotBlank(message = "O status do chamado não pode ser vazio.")
    private String status;

    @NotBlank(message = "A urgência do chamado não pode ser vazia.")
    private String urgency;

    @ManyToOne(optional = false)
    @NotNull(message = "Por favor, selecione um técnico responsável.")
    private Technician technician;

    @ManyToOne(optional = false)
    @NotNull(message = "Por favor, selecione o usuário que abriu o chamado.")
    private User user;

    public Ticket() {}

    public Ticket(Integer id) {
        this.id = id;
        this.title = "";
        this.description = "";
        this.status = "";
        this.urgency = "";
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUrgency() {
        return urgency;
    }

    public void setUrgency(String urgency) {
        this.urgency = urgency;
    }

    public Technician getTechnician() {
        return technician;
    }

    public void setTechnician(Technician technician) {
        this.technician = technician;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}