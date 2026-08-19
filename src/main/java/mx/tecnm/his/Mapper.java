package mx.tecnm.his;

public interface Mapper extends JpaRepository<Pacientes, Long> {
    List<Pacientes> findByNombre(String name);
}