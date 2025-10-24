package com.evaluacion.Service;

import java.util.List;
import java.util.Optional;
import com.evaluacion.Model.Cita;

public interface ICitasService {
    List<Cita> listar();
    Optional<Cita> buscarPorId(Integer id);
    Cita guardar(Cita cita);
    void eliminar(Integer id);
}
