package com.evaluacion.Service;

import java.util.List;
import java.util.Optional;
import com.evaluacion.Model.Servicio;

public interface IServiciosService {
    List<Servicio> listar();
    Optional<Servicio> buscarPorId(Integer id);
    Servicio guardar(Servicio servicio);
    void eliminar(Integer id);
}
