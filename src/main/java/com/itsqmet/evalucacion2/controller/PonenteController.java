package com.itsqmet.evalucacion2.controller;

import com.itsqmet.evalucacion2.model.Ponente;
import com.itsqmet.evalucacion2.repository.PonenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ponentes")
@CrossOrigin(origins = "*")
public class PonenteController {

    @Autowired
    private PonenteRepository ponenteRepository;


    @PostMapping
    public Ponente crear(@RequestBody Ponente ponente) {
        return ponenteRepository.save(ponente);
    }

    @GetMapping
    public List<Ponente> listar() {
        return ponenteRepository.findAll();
    }

    @GetMapping("/{id}")
    public Ponente obtenerPorId(@PathVariable Long id) {
        return ponenteRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Ponente actualizar(@PathVariable Long id, @RequestBody Ponente ponente) {
        ponente.setId(id);
        return ponenteRepository.save(ponente);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        ponenteRepository.deleteById(id);
    }




    @GetMapping("/especialidad/{keyword}")
    public List<Ponente> buscarPorEspecialidad(@PathVariable String keyword) {
        return ponenteRepository.findByEspecialidadContainingIgnoreCase(keyword);
    }
}
