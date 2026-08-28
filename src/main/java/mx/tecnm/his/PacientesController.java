package mx.tecnm.his;

import org.springframework.web.bind.annotation.*;
import java.util.*; 


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/paciente")
public class PacientesController {

   
    private final Mapper mapper;

    public PacientesController(Mapper mapper) {
        this.mapper = mapper;
    }

    @GetMapping
    public List<Paciente> obtenerPacientes() {
         return mapper.findAll();
    }
     // POST: insertar un paciente
    @PostMapping
    public Paciente insertarPaciente(@RequestBody Paciente paciente) {
        return mapper.save(paciente);
    }

}