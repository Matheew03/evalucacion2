package com.itsqmet.evalucacion2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PerfilPonente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(max = 500)
    private String biografia;

    @Size(max = 255)
    private String linkedin;

    @Size(max = 255)
    private String paginaWeb;

    @OneToOne
    @JoinColumn(name = "ponente_id", nullable = false)
    private Ponente ponente;
}
