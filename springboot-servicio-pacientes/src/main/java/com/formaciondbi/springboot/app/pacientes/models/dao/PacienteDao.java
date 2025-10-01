package com.formaciondbi.springboot.app.pacientes.models.dao;

import org.springframework.data.repository.CrudRepository;

import com.formaciondbi.springboot.app.pacientes.models.entity.Paciente;

public interface PacienteDao extends CrudRepository<Paciente,Long>{

}
