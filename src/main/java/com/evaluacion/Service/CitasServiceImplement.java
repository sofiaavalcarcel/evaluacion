package com.evaluacion.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.evaluacion.Model.Cita;
import com.evaluacion.Repository.ICitasRepository;

@Service
public class CitasServiceImplement implements ICitasService {

    @Autowired
    private ICitasRepository citasRepository;

    @Override
    public List<Cita> listar() {
        return citasRepository.findAll();
    }

    @Override
    public Optional<Cita> buscarPorId(Integer id) {
        return citasRepository.findById(id);
    }

    @Override
    public Cita guardar(Cita cita) {
        return citasRepository.save(cita);
    }

    @Override
    public void eliminar(Integer id) {
        citasRepository.deleteById(id);
    }
}
