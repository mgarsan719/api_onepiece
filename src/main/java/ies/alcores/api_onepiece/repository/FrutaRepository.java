package ies.alcores.api_onepiece.repository;

import ies.alcores.api_onepiece.model.Fruta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FrutaRepository extends JpaRepository<Fruta, Long> {

    @Query("SELECT f FROM Fruta f WHERE f.id BETWEEN 1 AND 5")
    List<Fruta> findIdBetween1and5();

    List<Fruta> findByTipoIgnoreCase(String tipo);

    List<Fruta> findByNombreContainingIgnoreCase(String nombre);
}
