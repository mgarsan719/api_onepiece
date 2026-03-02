package ies.alcores.api_onepiece.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "personaje")
public class Personaje {

    @Id
    private Long id;
    private String nombre;
    private int edad;
    private String faccion;
    private long recompensa;

    @OneToOne
    @JoinColumn(name = "id_fruta")
    private Fruta fruta;
}
