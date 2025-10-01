package com.formaciondbi.springboot.app.citas.clientes;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.formaciondbi.springboot.app.citas.models.Paciente;

@FeignClient(name="servicio-pacientes")
public interface PacienteClienteRest {
	
	@GetMapping("/listar")
	public List<Paciente> listar();

	@GetMapping("/ver/{id}")
	public Paciente detalle(@PathVariable Long id);
}
