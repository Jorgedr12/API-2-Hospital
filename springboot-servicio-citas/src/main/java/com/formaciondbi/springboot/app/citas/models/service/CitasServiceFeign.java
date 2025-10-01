package com.formaciondbi.springboot.app.citas.models.service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.context.annotation.Primary;

import com.formaciondbi.springboot.app.citas.clientes.PacienteClienteRest;
import com.formaciondbi.springboot.app.citas.models.Cita;
import com.formaciondbi.springboot.app.citas.models.dao.CitaDao;

@Service("serviceFeign")
@Primary 
public class CitasServiceFeign implements CitasService {

    @Autowired
    private PacienteClienteRest clienteFeign;

    @Autowired
    private CitaDao citaDao;

    @Override
    public List<Cita> findAll() {
        List<Cita> citas = StreamSupport.stream(citaDao.findAll().spliterator(), false)
                .collect(Collectors.toList());
        
        citas.forEach(cita -> {
            try {
                cita.setPaciente(clienteFeign.detalle(cita.getPacienteId()));
            } catch (Exception e) {
                cita.setPaciente(null);
            }
        });
        return citas;
    }

    @Override
    public Cita findByID(Long id) {
        Cita cita = citaDao.findById(id).orElse(null);

        if (cita != null) {
            try {
                cita.setPaciente(clienteFeign.detalle(cita.getPacienteId()));
            } catch (Exception e) {
                cita.setPaciente(null);
            }
        }
        
        return cita;
    }

    @Override
    public Cita save(Cita cita) {
        return citaDao.save(cita);
    }
    
    @Override
    public Cita update(Long id, Cita cita) {
        Cita citaExistente = citaDao.findById(id).orElse(null);
        if (citaExistente == null) {
            throw new RuntimeException("No existe la cita con ID " + id);
        }

        citaExistente.setMotivo(cita.getMotivo());
        citaExistente.setFechaCita(cita.getFechaCita());
        citaExistente.setEstado(cita.getEstado());
        citaExistente.setPacienteId(cita.getPacienteId());

        return citaDao.save(citaExistente);
    }
    
    @Override
    public void delete(Long id) {
        if (!citaDao.existsById(id)) {
            throw new RuntimeException("No existe la cita con ID " + id);
        }
        citaDao.deleteById(id);
    }
}