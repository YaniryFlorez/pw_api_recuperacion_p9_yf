package uce.edu.web.api.domain;

import java.time.LocalDate;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "paciente")
@SequenceGenerator(name = "seq_pac", sequenceName = "seq_pac", allocationSize = 1)
public class Paciente extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_pac")
    public Integer id;
    public String nombre;
    public String apellido;
    public String direccion;
    public LocalDate fechaNacimiento;
}
