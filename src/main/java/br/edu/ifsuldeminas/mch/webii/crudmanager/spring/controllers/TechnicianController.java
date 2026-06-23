package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Technician;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Ticket;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.TechnicianRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.TicketRepository;
import jakarta.validation.Valid;

@Controller
public class TechnicianController {

    @Autowired
    private TechnicianRepository technicianRepository;

    @Autowired
    private TicketRepository ticketRepository;

    @GetMapping("/technicians")
    public String listTechnicians(Model model) {
        List<Technician> technicians = technicianRepository.findAll();
        model.addAttribute("technicians", technicians);
        return "technicians";
    }

    @GetMapping("/technicians/form")
    public String technicianForm(@ModelAttribute("technician") Technician technician) {
        return "technician_form";
    }

    @PostMapping("/technicians/save")
    public String technicianSave(@ModelAttribute("technician") @Valid Technician technician, BindingResult errors) {
        if (errors.hasErrors()) {
            return "technician_form";
        }
        technicianRepository.save(technician);
        return "redirect:/technicians";
    }

    @GetMapping("/technicians/{id}")
    public String technicianUpdate(@PathVariable("id") Integer id, Model model) {
        Optional<Technician> techOpt = technicianRepository.findById(id);
        Technician technician = null;
        if (techOpt.isPresent()) {
            technician = techOpt.get();
        }
        model.addAttribute("technician", technician);
        return "technician_form";
    }

    @GetMapping("/technicians/delete/{id}")
    public String technicianDelete(@PathVariable("id") Integer id) {
        Optional<Technician> techOpt = technicianRepository.findById(id);
        if (techOpt.isPresent()) {
            Technician tech = techOpt.get();
            
            // Cascade delete tickets for this technician to prevent DB constraint errors
            List<Ticket> tickets = ticketRepository.findAll();
            for (Ticket ticket : tickets) {
                if (ticket.getTechnician() != null && ticket.getTechnician().getId().equals(id)) {
                    ticketRepository.delete(ticket);
                }
            }
            
            technicianRepository.delete(tech);
        }
        return "redirect:/technicians";
    }
}