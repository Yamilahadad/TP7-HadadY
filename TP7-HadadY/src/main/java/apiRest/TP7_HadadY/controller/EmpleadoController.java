package apiRest.TP7_HadadY.controller;

import apiRest.TP7_HadadY.model.Empleado;
import apiRest.TP7_HadadY.service.EmpleadoService;
import apiRest.TP7_HadadY.exception.RecursoNoEncontradoException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {
    private final EmpleadoService service;

    public EmpleadoController(EmpleadoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Empleado>> listar() {
        return ResponseEntity.ok(service.obtenerEmpleados());
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Empleado e) {
        try {
            return ResponseEntity.status(201).body(service.guardarEmpleado(e));
        } catch (Exception ex) {
            return ResponseEntity.status(400).body(ex.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.obtenerEmpleadoId(id));
        } catch (RecursoNoEncontradoException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @PostMapping("/cargo")
    public ResponseEntity<List<Empleado>> buscarPorCargo(@RequestBody String cargo) {
        return ResponseEntity.ok(service.buscarPorCargo(cargo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Empleado e) {
        try {
            return ResponseEntity.ok(service.actualizarEmpleado(id, e));
        } catch (RecursoNoEncontradoException ex) {
            return ResponseEntity.status(404).body(ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            service.eliminarEmpleadoID(id);
            return ResponseEntity.ok("Empleado eliminado");
        } catch (RecursoNoEncontradoException ex) {
            return ResponseEntity.status(404).body(ex.getMessage());
        }
    }
}