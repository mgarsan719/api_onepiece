package ies.alcores.api_onepiece.repository;

import ies.alcores.api_onepiece.model.Personaje;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PersonajeRepository extends JpaRepository<Personaje, Long> {

}
