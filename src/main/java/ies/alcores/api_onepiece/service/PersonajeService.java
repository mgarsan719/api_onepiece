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

    // Obtener todos los personajes (incluyendo su facción y recompensa)
    public List<Personaje> findAll(){
        return this.personajeRepository.findAll();
    }

    // Buscar un personaje específico por su ID
    public Optional<Personaje> findById(final Long id){
        return this.personajeRepository.findById(id);
    }
}
