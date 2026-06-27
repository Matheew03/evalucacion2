package com.itsqmet.evalucacion2.repository;

import com.itsqmet.evalucacion2.model.Ponente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PonenteRepository extends JpaRepository<Ponente, Long> {
    List<Ponente> findByEspecialidadContainingIgnoreCase(String keyword);
}
