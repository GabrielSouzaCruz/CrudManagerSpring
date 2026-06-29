package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // Marca a classe como um controller do Spring MVC
public class HomeController {

    @GetMapping("/") // Responde a requisições GET na URL raiz "/"
    public String home() {
        return "index";
    }

    @GetMapping("/login") // Responde a requisições GET na URL "/login"
    public String login() {
        return "login";
    }
}
