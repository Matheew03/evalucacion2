package com.itsqmet.evalucacion2.repository;

import com.itsqmet.evalucacion2.model.Patrocinador;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PatrocinadorRepository extends JpaRepository<Patrocinador, Long> {
    List<Patrocinador> findByMontoAporteBetweenOrderByMontoAporteDesc(Double min, Double max);
}
