package com.directorio.oficios.directorio_gestion.service;

import com.directorio.oficios.directorio_gestion.model.Profesional;
import com.directorio.oficios.directorio_gestion.repository.ProfesionalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
public class ProfesionalGestionService {

    private final ProfesionalRepository profesionalRepository;

    public ProfesionalGestionService(ProfesionalRepository profesionalRepository) {
        this.profesionalRepository = profesionalRepository;
    }

    @Transactional
    public Profesional registrarNuevo(Profesional profesional) {
        if (profesional.getNombreProfesional() == null || profesional.getNombreProfesional().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del profesional no puede estar vacío.");
        }

        return profesionalRepository.save(profesional);
    }

    @Transactional
    public Profesional actualizarDatos(Profesional profesional) {
        if (profesional.getId() == null || !profesionalRepository.existsById(profesional.getId())) {
            throw new IllegalArgumentException("Registro de profesional no encontrado para actualizar.");
        }

        return profesionalRepository.save(profesional);
    }

    @Transactional
    public void eliminarRegistro(Long id) {
        if (!profesionalRepository.existsById(id)) {
            throw new IllegalArgumentException("Registro de profesional con ID " + id + " no encontrado para eliminar.");
        }

        profesionalRepository.deleteById(id);
    }
}