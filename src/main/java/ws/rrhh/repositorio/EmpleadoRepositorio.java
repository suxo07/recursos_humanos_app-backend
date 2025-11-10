package ws.rrhh.repositorio;
import ws.rrhh.modelo.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EmpleadoRepositorio extends JpaRepository<Empleado, Integer> {

    // Puedes definir consultas personalizadas si lo deseas

    // Buscar empleados por nombre (usando coincidencia exacta)
    List<Empleado> findByNombre(String nombre);

    // Buscar empleados cuyo nombre contenga una cadena (como "LIKE %texto%")
    List<Empleado> findByNombreContainingIgnoreCase(String nombre);

    // Buscar empleados por departamento
    List<Empleado> findByDepartamento(String departamento);

    // Buscar empleados con sueldo mayor a un valor
    List<Empleado> findBySueldoGreaterThan(Double sueldo);

    // Buscar empleados con sueldo entre dos valores
    List<Empleado> findBySueldoBetween(Double min, Double max);
}
