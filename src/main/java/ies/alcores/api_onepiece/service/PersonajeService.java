package ies.alcores.api_onepiece.service;

import ies.alcores.api_onepiece.model.Personaje;
import ies.alcores.api_onepiece.repository.PersonajeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonajeService {

    @Autowired
    private PersonajeRepository personajeRepository;

    public List<Personaje> listarTodos() {
        return personajeRepository.findAllNativo();
    }
}
