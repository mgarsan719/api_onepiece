package ies.alcores.api_onepiece.service;

import ies.alcores.api_onepiece.model.Fruta;
import ies.alcores.api_onepiece.repository.FrutaRepository;
import ies.alcores.api_onepiece.repository.PersonajeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FrutaService {

    @Autowired
    private FrutaRepository frutaRepository;

    @Autowired
    private PersonajeRepository personajeRepository;

    public List<Fruta> listarTodas() {
        return frutaRepository.findAllNativo();
    }

    // SELECTS
    public List<Fruta> getRango() { return frutaRepository.findRangoEspecial(); }
    public List<Fruta> getPorTipo(String tipo) { return frutaRepository.findByTipoNativo(tipo); }
    public List<Fruta> getPorColor(String color) { return frutaRepository.findByColorNativo(color); }

    // INSERT
    @Transactional
    public void insertar(Fruta f) {
        frutaRepository.insertFrutaNativa(f.getNombre(), f.getTipo(), f.getColor(), f.getDescripcion());
    }

    // DELETE
    @Transactional
    public void borrar(Long id) {
        // Desvincular personajes primero para evitar error de FK
        personajeRepository.findAll().stream()
                .filter(p -> p.getFruta() != null && p.getFruta().getId().equals(id))
                .forEach(p -> {
                    p.setFruta(null);
                    personajeRepository.save(p);
                });

        frutaRepository.deleteFrutaNativa(id);
    }
}