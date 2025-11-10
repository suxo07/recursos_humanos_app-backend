package ws.rrhh.servicio;

import ws.rrhh.modelo.Empleado;
import ws.rrhh.repositorio.EmpleadoRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class EmpleadoServicioImpl implements EmpleadoServicio {

    private final EmpleadoRepositorio empleadoRepository;

    public EmpleadoServicioImpl(EmpleadoRepositorio empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    @Override
    public List<Empleado> listarEmpleados() {
        return empleadoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Empleado obtenerEmpleadoPorId(Integer idEmpleado) {
        return empleadoRepository.findById(idEmpleado).orElse(null);
    }

    @Override
    public Empleado guardarEmpleado(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    @Override
    public void eliminarEmpleado(Integer idEmpleado) {
        empleadoRepository.deleteById(idEmpleado);
    }

    @Override
    public List<Empleado> buscarPorNombre(String nombre) {
        return empleadoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    @Override
    public List<Empleado> buscarPorDepartamento(String departamento) {
        return empleadoRepository.findByDepartamento(departamento);
    }
}
