package com.evaluacion.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.evaluacion.Model.Servicio;

@Repository
public interface IServiciosRepository extends JpaRepository<Servicio, Integer> {
}
