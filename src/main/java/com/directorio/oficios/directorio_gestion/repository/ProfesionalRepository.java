package com.directorio.oficios.directorio_gestion.repository;

import com.directorio.oficios.directorio_gestion.model.Profesional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProfesionalRepository extends JpaRepository<Profesional, Long> {

}