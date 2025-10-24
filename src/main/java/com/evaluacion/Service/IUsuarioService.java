package com.evaluacion.Service;

import java.util.List;
import java.util.Optional;
import com.evaluacion.Model.Usuario;

public interface IUsuarioService {
    List<Usuario> listar();
    Optional<Usuario> buscarPorId(Integer id);
    Usuario guardar(Usuario usuario);
    void eliminar(Integer id);
}
