package com.formaciondbi.springboot.app.citas.models.service;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.formaciondbi.springboot.app.citas.models.dao.CitaDao;
import com.formaciondbi.springboot.app.citas.models.Cita;
import com.formaciondbi.springboot.app.citas.models.Paciente;

@Service("serviceRestTemplate")
public class CitasServiceImpl implements CitasService {

    @Autowired
    private RestTemplate clienteRest;
    
    @Autowired
    private CitaDao citaDao;

    @Override
    public List<Cita> findAll() {
        List<Paciente> pacientes = Arrays.asList(clienteRest.getForObject("http://servicio-pacientes/listar", Paciente[].class));

        return pacientes.stream().map(p -> {
            Cita cita = new Cita();
            cita.setPacienteId(p.getId()); 
            return cita;
        }).collect(Collectors.toList());
    }

    @Override
    public Cita findByID(Long id) {
        Map<String, String> pathVariables = new HashMap<>();
        pathVariables.put("id", id.toString());
        
        Paciente paciente = clienteRest.getForObject(
                "http://servicio-pacientes/ver/{id}",
                Paciente.class,
                pathVariables
        );
        
        Cita cita = new Cita();
        cita.setPacienteId(paciente.getId());
        
        return cita;
    }

	/**
	 * Guarda una nueva cita en la base de datos.
	 * * @param cita El objeto Cita a persistir.
	 * @return La cita guardada, incluyendo su ID generado.
	 */
	@Override
	public Cita save(Cita cita) {
		// --- Lógica del método save ---
        
        // (Opcional pero recomendado) Validar que el paciente realmente existe
        // antes de guardar la cita para mantener la integridad de los datos.
        try {
            clienteRest.getForObject("http://servicio-pacientes/ver/" + cita.getPacienteId(), Paciente.class);
        } catch (HttpClientErrorException.NotFound e) {
            // Si el servicio de pacientes devuelve un 404, lanzamos una excepción.
            throw new RuntimeException("No se puede crear la cita: el paciente con ID " + cita.getPacienteId() + " no existe.");
        }
        
        // 2. Utiliza el DAO para guardar la entidad en la base de datos.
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