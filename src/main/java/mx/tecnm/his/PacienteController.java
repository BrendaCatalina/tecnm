package mx.tecnm.his;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin(origins = "*")
public class PacienteController {

    ArrayList<Paciente> pacientes = new ArrayList<>();

    public PacienteController() {

        pacientes.add(new Paciente(
            "001",
            "Juan Pérez",
            "DNI123",
            "Activo",
            45,
            "2023-10-12"
        ));

        pacientes.add(new Paciente(
            "002",
            "Maria Lopez",
            "CURP456",
            "Hospitalizado",
            32,
            "2023-11-01"
        ));

        pacientes.add(new Paciente(
            "003",
            "Carlos Ruiz",
            "DNI789",
            "Ambulatorio",
            67,
            "2023-09-20"
        ));
    }

    @GetMapping
    public List<Paciente> obtenerPacientes() {
        return pacientes;
    }
}