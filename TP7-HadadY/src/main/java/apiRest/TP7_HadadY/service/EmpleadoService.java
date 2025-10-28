package apiRest.TP7_HadadY.service;

import apiRest.TP7_HadadY.model.Empleado;
import apiRest.TP7_HadadY.repository.EmpleadoRepository;
import apiRest.TP7_HadadY.exception.RecursoNoEncontradoException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoService {
    private final EmpleadoRepository repo;

    public EmpleadoService(EmpleadoRepository repo) {
        this.repo = repo;
    }

    public Empleado guardarEmpleado(Empleado e) throws Exception {
        if (e.getCargo() == null || e.getCargo().isBlank())
            throw new Exception("El cargo del empleado es obligatorio.");
        return repo.save(e);
    }

    public List<Empleado> obtenerEmpleados() {
        return repo.findAll();
    }

    public Empleado obtenerEmpleadoId(Long id) throws RecursoNoEncontradoException {
        return repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Empleado no encontrado"));
    }

    public void eliminarEmpleadoID(Long id) throws RecursoNoEncontradoException {
        if (!repo.existsById(id)) throw new RecursoNoEncontradoException("Empleado no existe");
        repo.deleteById(id);
    }

    public Empleado actualizarEmpleado(Long id, Empleado nuevo) throws RecursoNoEncontradoException {
        Empleado actual = obtenerEmpleadoId(id);
        actual.setNombre(nuevo.getNombre());
        actual.setCargo(nuevo.getCargo());
        return repo.save(actual);
    }

    public List<Empleado> buscarPorCargo(String cargo) {
        return repo.findByCargo(cargo);
    }
}