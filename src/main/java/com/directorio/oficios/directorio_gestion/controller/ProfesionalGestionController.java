package com.directorio.oficios.directorio_gestion.controller;

import com.directorio.oficios.directorio_gestion.model.Profesional;
import com.directorio.oficios.directorio_gestion.service.ProfesionalGestionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profesionales")
public class ProfesionalGestionController {

    private final ProfesionalGestionService gestionService;

    public ProfesionalGestionController(ProfesionalGestionService gestionService) {
        this.gestionService = gestionService;
    }

    @PostMapping
    public ResponseEntity<Profesional> registrarNuevo(@RequestBody Profesional profesional) {
        try {
            Profesional nuevoProfesional = gestionService.registrarNuevo(profesional);
            return new ResponseEntity<>(nuevoProfesional, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {

            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping
    public ResponseEntity<Profesional> actualizar(@RequestBody Profesional profesional) {
        try {
            Profesional actualizado = gestionService.actualizarDatos(profesional);
            return ResponseEntity.ok(actualizado);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            gestionService.eliminarRegistro(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}