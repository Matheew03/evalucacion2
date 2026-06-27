package com.itsqmet.evalucacion2.repository;

import com.itsqmet.evalucacion2.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EventoRepository extends JpaRepository<Evento, Long> {
    List<Evento> findByTipoOrderByNombreAsc(String tipo);
    List<Evento> findByCapacidadGreaterThanEqualAndPonenteId(Integer capacidad, Long ponenteId);
    List<Evento> findByPonenteIdOrderByFechaDesc(Long ponenteId);
}
