package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Address;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Technician;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Ticket;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.AdrressRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.TechnicianRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.TicketRepository;
import jakarta.validation.Valid;

@Controller // Marca a classe como um controller do Spring MVC
public class TechnicianController {

    @Autowired // Injeta automaticamente o repositório
    private TechnicianRepository technicianRepository;

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private AdrressRepository addressRepository;

    @GetMapping("/technicians") // Lista todos os técnicos com busca e paginação
    public String listTechnicians(
            @RequestParam(name = "search", defaultValue = "") String search,
            @PageableDefault(size = 5, sort = "name") Pageable pageable,
            Model model) {

        Page<Technician> page;
        if (search.isEmpty()) {
            page = technicianRepository.findAll(pageable);
        } else {
            page = technicianRepository.search(search, pageable);
        }
        model.addAttribute("technicians", page);
        model.addAttribute("search", search);
        return "technicians";
    }

    @GetMapping("/technicians/form") // Abre formulário para cadastrar novo técnico
    public String technicianForm(@ModelAttribute("technician") Technician technician) {
        return "technician_form";
    }

    @PostMapping("/technicians/save") // Salva (cria ou atualiza) um técnico
    public String technicianSave(
            @ModelAttribute("technician") @Valid Technician technician,
            BindingResult errors,
            RedirectAttributes redirect) {

        if (errors.hasErrors()) {
            return "technician_form";
        }
        boolean isNew = (technician.getId() == null);
        addressRepository.save(technician.getAddress());
        addressRepository.flush();
        technicianRepository.save(technician);
        redirect.addFlashAttribute("message",
                isNew ? "Técnico cadastrado com sucesso." : "Técnico alterado com sucesso.");
        redirect.addFlashAttribute("alertType", "success");
        return "redirect:/technicians";
    }

    @GetMapping("/technicians/{id}") // Carrega dados de um técnico para edição
    public String technicianUpdate(
            @PathVariable("id") Integer id,
            Model model) {

        Optional<Technician> techOpt = technicianRepository.findById(id);
        Technician technician = null;
        if (techOpt.isPresent()) {
            technician = techOpt.get();
        }
        model.addAttribute("technician", technician);
        return "technician_form";
    }

    @GetMapping("/technicians/delete/{id}") // Exclui um técnico (bloqueia se tiver chamados)
    public String technicianDelete(
            @PathVariable("id") Integer id,
            RedirectAttributes redirect) {

        Optional<Technician> techOpt = technicianRepository.findById(id);

        if (techOpt.isPresent()) {
            Technician tech = techOpt.get();

            List<Ticket> tickets = ticketRepository.findByTechnicianId(id);
            if (!tickets.isEmpty()) {
                redirect.addFlashAttribute("blocked", true);
                redirect.addFlashAttribute("blockMessage",
                        "Não é possível excluir \"" + tech.getName()
                                + "\" pois existem chamados vinculados a este técnico. Exclua os chamados antes.");
                return "redirect:/tickets";
            }

            Address address = tech.getAddress();
            technicianRepository.delete(tech);
            if (address != null) {
                addressRepository.delete(address);
            }
            redirect.addFlashAttribute("message", "Técnico excluído com sucesso.");
            redirect.addFlashAttribute("alertType", "success");
        } else {
            redirect.addFlashAttribute("message", "Técnico não encontrado.");
            redirect.addFlashAttribute("alertType", "danger");
        }
        return "redirect:/technicians";
    }
}
