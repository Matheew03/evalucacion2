package com.itsqmet.evalucacion2.controller;

import com.itsqmet.evalucacion2.model.Patrocinador;
import com.itsqmet.evalucacion2.repository.PatrocinadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patrocinadores")
@CrossOrigin(origins = "*")
public class PatrocinadorController {

    @Autowired
    private PatrocinadorRepository patrocinadorRepository;


    @PostMapping
    public Patrocinador crear(@RequestBody Patrocinador patrocinador) {
        return patrocinadorRepository.save(patrocinador);
    }

    @GetMapping
    public List<Patrocinador> listar() {
        return patrocinadorRepository.findAll();
    }

    @GetMapping("/{id}")
    public Patrocinador obtenerPorId(@PathVariable Long id) {
        return patrocinadorRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Patrocinador actualizar(@PathVariable Long id, @RequestBody Patrocinador patrocinador) {
        patrocinador.setId(id);
        return patrocinadorRepository.save(patrocinador);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        patrocinadorRepository.deleteById(id);
    }




    
    @GetMapping("/aporte/{min}/{max}")
    public List<Patrocinador> listarPorRangoAporte(
            @PathVariable Double min,
            @PathVariable Double max) {
        return patrocinadorRepository.findByMontoAporteBetweenOrderByMontoAporteDesc(min, max);
    }
}
