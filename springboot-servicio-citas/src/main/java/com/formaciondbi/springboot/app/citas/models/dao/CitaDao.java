package com.formaciondbi.springboot.app.citas.models.dao;

import org.springframework.data.repository.CrudRepository;
import com.formaciondbi.springboot.app.citas.models.Cita;

public interface CitaDao extends CrudRepository<Cita, Long> {

}