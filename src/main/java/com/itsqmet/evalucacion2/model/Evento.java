package com.itsqmet.evalucacion2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 5, max = 150)
    private String nombre;

    @NotBlank
    private String tipo;

    @NotBlank
    private String fecha;

    @NotNull
    @Min(1)
    private Integer capacidad;

    @ManyToOne
    @JoinColumn(name = "ponente_id", nullable = false)
    private Ponente ponente;
}
