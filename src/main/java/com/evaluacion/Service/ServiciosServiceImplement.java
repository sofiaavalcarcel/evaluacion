package com.evaluacion.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.evaluacion.Model.Servicio;
import com.evaluacion.Repository.IServiciosRepository;

@Service
public class ServiciosServiceImplement implements IServiciosService {

    @Autowired
    private IServiciosRepository serviciosRepository;

    @Override
    public List<Servicio> listar() {
        return serviciosRepository.findAll();
    }

    @Override
    public Optional<Servicio> buscarPorId(Integer id) {
        return serviciosRepository.findById(id);
    }

    @Override
    public Servicio guardar(Servicio servicio) {
        return serviciosRepository.save(servicio);
    }

    @Override
    public void eliminar(Integer id) {
        serviciosRepository.deleteById(id);
    }
}
