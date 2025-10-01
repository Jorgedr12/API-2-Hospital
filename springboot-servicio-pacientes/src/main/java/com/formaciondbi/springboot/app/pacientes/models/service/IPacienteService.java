package com.formaciondbi.springboot.app.pacientes.models.service;

import java.util.List;

import com.formaciondbi.springboot.app.pacientes.models.entity.Paciente;

public interface IPacienteService {
	public List<Paciente> findAll();
	public Paciente findById(Long id);
	public Paciente save(Paciente paciente);
    public void delete(Long id);
    public Paciente update(Long id, Paciente paciente);
}
