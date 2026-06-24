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
    public String listTechnicians(@RequestParam(name = "search", defaultValue = "") String search,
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

    @GetMapping("/technicians/form")
    public String technicianForm(@ModelAttribute("technician") Technician technician) {
        return "technician_form";
    }

    @PostMapping("/technicians/save")
    public String technicianSave(@ModelAttribute("technician") @Valid Technician technician,
                                  BindingResult errors,
                                  RedirectAttributes redirect) {
        if (errors.hasErrors()) {
            return "technician_form";
        }
        boolean isNew = (technician.getId() == null);
        technicianRepository.save(technician);
        redirect.addFlashAttribute("message", isNew ? "Técnico cadastrado com sucesso." : "Técnico alterado com sucesso.");
        redirect.addFlashAttribute("alertType", "success");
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
    public String technicianDelete(@PathVariable("id") Integer id,
                                    RedirectAttributes redirect) {
        Optional<Technician> techOpt = technicianRepository.findById(id);
        if (techOpt.isPresent()) {
            Technician tech = techOpt.get();
            
            List<Ticket> tickets = ticketRepository.findByTechnicianId(id);
            boolean hasOpen = tickets.stream().anyMatch(t -> !"Resolvido".equals(t.getStatus()));
            if (hasOpen) {
                redirect.addFlashAttribute("blocked", true);
                redirect.addFlashAttribute("blockMessage", "Não é possível excluir \"" + tech.getName() + "\" pois existem chamados em aberto para este técnico. Exclua ou resolva os chamados antes.");
                return "redirect:/technicians";
            }
            
            ticketRepository.deleteAll(tickets);
            
            technicianRepository.delete(tech);
            redirect.addFlashAttribute("message", "Técnico excluído com sucesso.");
            redirect.addFlashAttribute("alertType", "success");
        } else {
            redirect.addFlashAttribute("message", "Técnico não encontrado.");
            redirect.addFlashAttribute("alertType", "danger");
        }
        return "redirect:/technicians";
    }
}