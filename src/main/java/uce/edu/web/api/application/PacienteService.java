package uce.edu.web.api.application;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.web.api.application.Representation.PacienteRepresentation;
import uce.edu.web.api.domain.Paciente;
import uce.edu.web.api.infraestructure.PacienteRepository;

@ApplicationScoped
@Transactional
public class PacienteService {

    @Inject
    PacienteRepository pacienteRepository;

    private PacienteRepresentation mapperToPr(Paciente paciente) {
        PacienteRepresentation pac = new PacienteRepresentation();
        pac.id = paciente.id;
        pac.nombre = paciente.nombre;
        pac.apellido = paciente.apellido;
        pac.direccion = paciente.direccion;
        pac.fechaNacimiento = paciente.fechaNacimiento;
        return pac;
    }

    private Paciente mapperToRe(PacienteRepresentation pacienteR) {
        Paciente pac = new Paciente();
        pac.nombre = pacienteR.nombre;
        pac.apellido = pacienteR.apellido;
        pac.direccion = pacienteR.direccion;
        pac.fechaNacimiento = pacienteR.fechaNacimiento;
        return pac;
    }

    public void crearPaciente(PacienteRepresentation pac) {
        this.pacienteRepository.persist(this.mapperToRe(pac));
    }

    public List<PacienteRepresentation> obtenerTodos() {
        List<PacienteRepresentation> pacientes = new ArrayList<>();
        for (Paciente pac : pacienteRepository.listAll()) {
            pacientes.add(this.mapperToPr(pac));
        }
        return pacientes;
    }

    public PacienteRepresentation obtenerPorId(Integer id) {
        return this.mapperToPr(this.pacienteRepository.findById(id.longValue()));
    }
}
