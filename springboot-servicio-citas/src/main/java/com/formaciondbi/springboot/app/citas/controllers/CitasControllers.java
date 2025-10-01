package com.formaciondbi.springboot.app.citas.controllers;

import java.util.List;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.formaciondbi.springboot.app.citas.models.Cita;
import com.formaciondbi.springboot.app.citas.models.Paciente;
import com.formaciondbi.springboot.app.citas.models.service.CitasService;
import com.netflix.hystrix.contrib.javanica.annotation.HystrixCommand;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
public class CitasControllers {
	
	@Autowired
	@Qualifier("serviceFeign")
	private CitasService citasService;
	
	@GetMapping("/listar")
	public List<Cita> listar() {
		return citasService.findAll();
	}
	
	@HystrixCommand(fallbackMethod = "metodoAlternativo")
	@GetMapping("/ver/{id}")
	public Cita detalle(@PathVariable Long id) {
		return citasService.findByID(id);
	}

    @PostMapping("/crear")
    @ResponseStatus(HttpStatus.CREATED)
    public Cita crear(@RequestBody Cita cita) {
        return citasService.save(cita);
    }
    
    @PutMapping("/editar/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Cita editar(@PathVariable Long id, @RequestBody Cita cita) {
        return citasService.update(id, cita);
    }
    
    @DeleteMapping("/eliminar/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        citasService.delete(id);
    }
	

	public Cita metodoAlternativo(Long id) {
		Cita cita = new Cita();
		Paciente paciente = new Paciente();
		
		cita.setId(id);
		cita.setMotivo("Consulta General (Datos no disponibles)");
        cita.setFechaCita(new Date());

		paciente.setId(0L); 
		paciente.setNombre("Paciente no disponible");
		paciente.setApellido("Por favor, intente más tarde");
		
		cita.setPaciente(paciente);
		
		return cita;
	}
}