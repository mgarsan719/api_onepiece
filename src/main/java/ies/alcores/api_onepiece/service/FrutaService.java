package ies.alcores.api_onepiece.service;

import ies.alcores.api_onepiece.model.Fruta;
import ies.alcores.api_onepiece.repository.FrutaRepository; // Asegúrate de importar tu Repo
import ies.alcores.api_onepiece.repository.PersonajeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FrutaService {

    @Autowired
    private FrutaRepository frutaRepository;

    @Autowired
    private PersonajeRepository personajeRepository; // Inyectamos el repo de personajes

    public Fruta save(Fruta fruta) {
        return frutaRepository.save(fruta);
    }

    @Transactional
    public void delete(Long id) {
        // Buscamos si algún personaje tiene esta fruta y la ponemos a null
        personajeRepository.findAll().stream()
                .filter(p -> p.getFruta() != null && p.getFruta().getId().equals(id))
                .forEach(p -> {
                    p.setFruta(null);
                    personajeRepository.save(p);
                });

        frutaRepository.deleteById(id);
    }

    public List<Fruta> findIdBetween1and5() {
        return frutaRepository.findIdBetween1and5();
    }

    public List<Fruta> findByTipo(String tipo) {
        return frutaRepository.findByTipoIgnoreCase(tipo);
    }

    public List<Fruta> findByNombre(String nombre) {
        return frutaRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Fruta> findAll() {
        return this.frutaRepository.findAll();
    }
}