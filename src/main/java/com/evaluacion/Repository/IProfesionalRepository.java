package com.evaluacion.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.evaluacion.Model.Profesional;

@Repository
public interface IProfesionalRepository extends JpaRepository<Profesional, Integer> {
}
