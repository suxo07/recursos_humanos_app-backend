package ws.rrhh.servicio;

import ws.rrhh.modelo.Empleado;
import java.util.List;
import java.util.Optional;

public interface EmpleadoServicio {

    // Obtener todos los empleados
    List<Empleado> listarEmpleados();

    // Buscar empleado por ID
    Empleado obtenerEmpleadoPorId(Integer idEmpleado);

    // Crea o actualizar empleado
    Empleado guardarEmpleado(Empleado empleado);

    // Eliminar empleado por ID
    void eliminarEmpleado(Integer idEmpleado);

    // Consultas adicionales
    List<Empleado> buscarPorNombre(String nombre);

    List<Empleado> buscarPorDepartamento(String departamento);
}
