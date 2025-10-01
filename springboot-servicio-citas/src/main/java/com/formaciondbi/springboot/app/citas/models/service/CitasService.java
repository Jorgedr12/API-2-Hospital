package com.formaciondbi.springboot.app.citas.models.service;

import java.util.List;

import com.formaciondbi.springboot.app.citas.models.Cita;

public interface CitasService {
	
	public List<Cita> findAll();
	public Cita findByID(Long id);
    public Cita save(Cita cita);
}