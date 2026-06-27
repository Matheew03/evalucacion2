package com.itsqmet.evalucacion2.controller;

import com.itsqmet.evalucacion2.model.PerfilPonente;
import com.itsqmet.evalucacion2.repository.PerfilPonenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/perfiles")
@CrossOrigin(origins = "*")
public class PerfilPonenteController {

    @Autowired
    private PerfilPonenteRepository perfilRepository;


    @PostMapping
    public PerfilPonente crear(@RequestBody PerfilPonente perfil) {
        return perfilRepository.save(perfil);
    }

    @GetMapping
    public List<PerfilPonente> listar() {
        return perfilRepository.findAll();
    }

    @GetMapping("/{id}")
    public PerfilPonente obtenerPorId(@PathVariable Long id) {
        return perfilRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public PerfilPonente actualizar(@PathVariable Long id, @RequestBody PerfilPonente perfil) {
        perfil.setId(id);
        return perfilRepository.save(perfil);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        perfilRepository.deleteById(id);
    }
}
