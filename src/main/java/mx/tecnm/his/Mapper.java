package mx.tecnm.his;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Mapper extends JpaRepository<Pacientes, Long> {

    List<Pacientes> findByNombre(String name);
}