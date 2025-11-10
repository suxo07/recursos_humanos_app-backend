package ws.rrhh.controlador;

import ws.rrhh.modelo.Empleado;
import ws.rrhh.servicio.EmpleadoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/empleados")
@CrossOrigin(origins = "*") // Permite peticiones desde cualquier origen (útil para pruebas con frontends)
public class EmpleadoControlador {

    private final EmpleadoServicio empleadoServicio;

    @Autowired
    public EmpleadoControlador(EmpleadoServicio empleadoServicio) {
        this.empleadoServicio = empleadoServicio;
    }

    // ============================
    // LISTAR TODOS LOS EMPLEADOS
    // ============================
    @GetMapping
    public ResponseEntity<List<Empleado>> listarEmpleados() {
        //List<Empleado> empleados = empleadoServicio.listarEmpleados();
        //return new ResponseEntity<>(empleados, HttpStatus.OK);
        return ResponseEntity.ok(empleadoServicio.listarEmpleados());
    }

    // ============================
    // OBTENER EMPLEADO POR ID
    // ============================
    @GetMapping("/{id}")
    public ResponseEntity<Empleado> obtenerEmpleadoPorId(@PathVariable Integer id) {
        Empleado empleado = empleadoServicio.obtenerEmpleadoPorId(id);
        if (empleado != null) {
            return new ResponseEntity<>(empleado, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // ============================
    // CREAR NUEVO EMPLEADO
    // ============================
    @PostMapping
    public ResponseEntity<Empleado> guardarEmpleado(@RequestBody Empleado empleado) {
        // Ignoramos un id entrante para evitar conflictos
        empleado.setIdEmpleado(null);
        Empleado nuevoEmpleado = empleadoServicio.guardarEmpleado(empleado);
        URI location = URI.create("/api/empleados/" + nuevoEmpleado.getIdEmpleado());
        return ResponseEntity.created(location).body(nuevoEmpleado);
    }

    // ============================
    // ACTUALIZAR EMPLEADO
    // ============================
    @PutMapping("/{id}")
    public ResponseEntity<Empleado> actualizarEmpleado(@PathVariable Integer id, @RequestBody Empleado empleado) {
        Empleado existente = empleadoServicio.obtenerEmpleadoPorId(id);
        if (existente == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        existente.setNombre(empleado.getNombre());
        existente.setDepartamento(empleado.getDepartamento());
        existente.setSueldo(empleado.getSueldo());

        Empleado actualizado = empleadoServicio.guardarEmpleado(existente);
        return new ResponseEntity<>(actualizado, HttpStatus.OK);
    }

    // ============================
    // ELIMINAR EMPLEADO
    // ============================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEmpleado(@PathVariable Integer id) {
        Empleado existente = empleadoServicio.obtenerEmpleadoPorId(id);
        if (existente == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        empleadoServicio.eliminarEmpleado(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // ============================
    // BUSCAR POR NOMBRE
    // ============================
    @GetMapping("/buscar/nombre/{nombre}")
    public ResponseEntity<List<Empleado>> buscarPorNombre(@PathVariable String nombre) {
        List<Empleado> empleados = empleadoServicio.buscarPorNombre(nombre);
        return new ResponseEntity<>(empleados, HttpStatus.OK);
    }

    // ============================
    // BUSCAR POR DEPARTAMENTO
    // ============================
    @GetMapping("/buscar/departamento/{departamento}")
    public ResponseEntity<List<Empleado>> buscarPorDepartamento(@PathVariable String departamento) {
        List<Empleado> empleados = empleadoServicio.buscarPorDepartamento(departamento);
        return new ResponseEntity<>(empleados, HttpStatus.OK);
    }
}
