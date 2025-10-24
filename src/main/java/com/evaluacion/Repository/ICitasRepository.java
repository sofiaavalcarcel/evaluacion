package com.evaluacion.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.evaluacion.Model.Cita;

@Repository
public interface ICitasRepository extends JpaRepository<Cita, Integer> {
}
