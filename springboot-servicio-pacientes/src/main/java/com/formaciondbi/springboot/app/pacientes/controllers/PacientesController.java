package com.formaciondbi.springboot.app.pacientes.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.formaciondbi.springboot.app.pacientes.models.entity.Paciente;
import com.formaciondbi.springboot.app.pacientes.models.service.IPacienteService;


@RestController
public class PacientesController {
	
	@Value("${server.port}")
	private Integer port;
	
	@Autowired
	private Environment env;
	
	@Autowired
	private IPacienteService pacienteService;
	
	@GetMapping("/listar")
	public List<Paciente> listar(){
		return pacienteService.findAll().stream().map(paciente -> {
			// Si mantienes el campo "port" transitorio en Paciente, descomenta:
			// paciente.setPort(Integer.parseInt(env.getProperty("local.server.port")));
			return paciente;
		}).collect(Collectors.toList());
	}
	
	@GetMapping("/ver/{id}")
	public Paciente detalle(@PathVariable Long id) {
		Paciente paciente = pacienteService.findById(id);
		// Si mantienes el campo "port", puedes setearlo aquí:
		// paciente.setPort(port);
		return paciente;
	}
	
    @PostMapping("/crear")
    public Paciente crear(@RequestBody Paciente paciente) {
        return pacienteService.save(paciente);
    }
    
    @PutMapping("/editar/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Paciente editar(@PathVariable Long id, @RequestBody Paciente paciente) {
        return pacienteService.update(id, paciente);
    }

    @DeleteMapping("/eliminar/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        pacienteService.delete(id);
    }
	
}