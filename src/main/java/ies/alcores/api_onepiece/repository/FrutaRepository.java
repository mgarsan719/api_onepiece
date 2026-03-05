package ies.alcores.api_onepiece.repository;

import ies.alcores.api_onepiece.model.Fruta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FrutaRepository extends JpaRepository<Fruta, Long> {

    @Query(value = "SELECT * FROM frutaDiablo", nativeQuery = true)
    List<Fruta> findAllNativo();

    // 1. SELECT: Rango de IDs
    @Query(value = "SELECT * FROM frutaDiablo WHERE id BETWEEN 1 AND 5", nativeQuery = true)
    List<Fruta> findRangoEspecial();

    // 2. SELECT: Por tipo
    @Query(value = "SELECT * FROM frutaDiablo WHERE tipo = :tipo", nativeQuery = true)
    List<Fruta> findByTipoNativo(@Param("tipo") String tipo);

    // 3. SELECT: Por color
    @Query(value = "SELECT * FROM frutaDiablo WHERE color = :color", nativeQuery = true)
    List<Fruta> findByColorNativo(@Param("color") String color);

    // 4. INSERT: Insertar fruta manualmente
    @Modifying
    @Query(value = "INSERT INTO frutaDiablo (nombre, tipo, color, descripcion) VALUES (:nom, :tip, :col, :des)", nativeQuery = true)
    void insertFrutaNativa(@Param("nom") String nombre, @Param("tip") String tipo, @Param("col") String color, @Param("des") String descripcion);

    // 5. DELETE: Borrar por ID
    @Modifying
    @Query(value = "DELETE FROM frutaDiablo WHERE id = :id", nativeQuery = true)
    void deleteFrutaNativa(@Param("id") Long id);
}