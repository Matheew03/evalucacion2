package com.itsqmet.evalucacion2.controller;

import com.itsqmet.evalucacion2.model.Evento;
import com.itsqmet.evalucacion2.repository.EventoRepository;
import com.itsqmet.evalucacion2.service.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/eventos")
@CrossOrigin(origins = "*")
public class EventoController {

    @Autowired
    private EventoRepository eventoRepository;

    @Autowired
    private EventoService eventoService;

    // CRUD básico
    @PostMapping
    public Evento crear(@RequestBody Evento evento) {
        return eventoRepository.save(evento);
    }

    @GetMapping
    public List<Evento> listar() {
        return eventoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Evento obtenerPorId(@PathVariable Long id) {
        return eventoRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Evento actualizar(@PathVariable Long id, @RequestBody Evento evento) {
        evento.setId(id);
        return eventoRepository.save(evento);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        eventoRepository.deleteById(id);
    }


    @GetMapping("/reporte/pdf")
    public ResponseEntity<byte[]> generarReportePDF() throws IOException {
        byte[] pdf = eventoService.generarReportePDF();
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=reporte_eventos.pdf")
                .contentType(org.springframework.http.MediaType.APPLICATION_PDF)
                .body(pdf);
    }



    
    @GetMapping("/tipo/{tipo}")
    public List<Evento> listarPorTipo(@PathVariable String tipo) {
        return eventoRepository.findByTipoOrderByNombreAsc(tipo);
    }

    @GetMapping("/capacidad/{capacidad}/ponente/{ponenteId}")
    public List<Evento> listarPorCapacidadYPonente(
            @PathVariable Integer capacidad,
            @PathVariable Long ponenteId) {
        return eventoRepository.findByCapacidadGreaterThanEqualAndPonenteId(capacidad, ponenteId);
    }

    @GetMapping("/ponente/{ponenteId}/ordenados")
    public List<Evento> listarPorPonenteOrdenados(@PathVariable Long ponenteId) {
        return eventoRepository.findByPonenteIdOrderByFechaDesc(ponenteId);
    }
}
