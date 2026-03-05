package ies.alcores.api_onepiece.controller;

import ies.alcores.api_onepiece.model.Personaje;
import ies.alcores.api_onepiece.service.PersonajeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/personaje")
public class PersonajeController {

    @Autowired
    private PersonajeService personajeService;

    @GetMapping("/listar")
    public List<Personaje> listar() {
        return personajeService.listarTodos();
    }
}