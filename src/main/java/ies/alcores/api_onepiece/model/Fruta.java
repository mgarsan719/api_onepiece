package ies.alcores.api_onepiece.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "frutaDiablo")
public class Fruta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // IMPORTANTE para el auto_increment
    private Long id;
    private String nombre;
    private String tipo;
    private String color;
    private String descripcion;
}
