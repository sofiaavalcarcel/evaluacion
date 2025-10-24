package com.evaluacion.Service;

import java.util.List;
import java.util.Optional;
import com.evaluacion.Model.Profesional;

public interface IProfesionalService {
    List<Profesional> listar();
    Optional<Profesional> buscarPorId(Integer id);
    Profesional guardar(Profesional profesional);
    void eliminar(Integer id);
}
