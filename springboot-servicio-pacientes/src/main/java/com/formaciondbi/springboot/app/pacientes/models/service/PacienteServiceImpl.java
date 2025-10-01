package com.formaciondbi.springboot.app.pacientes.models.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.formaciondbi.springboot.app.pacientes.models.dao.PacienteDao;
import com.formaciondbi.springboot.app.pacientes.models.entity.Paciente;

import org.springframework.transaction.annotation.Transactional;

@Service
public class PacienteServiceImpl implements IPacienteService{
	
	@Autowired
	private PacienteDao pacientedao;
	
	@Override
	@Transactional(readOnly = true)
	public List<Paciente> findAll() {
		
		return (List<Paciente>) pacientedao.findAll();
	}

	@Override
	@Transactional(readOnly = true)
	public Paciente findById(Long id) {

		return pacientedao.findById(id).orElse(null);
	}
	
    @Override
    @Transactional
    public Paciente save(Paciente paciente) {
        return pacientedao.save(paciente);
    }
    
    @Transactional
    public void delete(Long id) {
        pacientedao.deleteById(id);
    }

    @Override
    @Transactional
    public Paciente update(Long id, Paciente paciente) {
        Paciente pacienteExistente = pacientedao.findById(id).orElse(null);
        if (pacienteExistente == null) {
            throw new RuntimeException("No existe el paciente con ID " + id);
        }

        pacienteExistente.setNombre(paciente.getNombre());
        pacienteExistente.setApellido(paciente.getApellido());
        pacienteExistente.setFechaNacimiento(paciente.getFechaNacimiento());
        pacienteExistente.setSexo(paciente.getSexo());
        pacienteExistente.setTelefono(paciente.getTelefono());
        pacienteExistente.setNss(paciente.getNss());

        return pacientedao.save(pacienteExistente);
    }
}
