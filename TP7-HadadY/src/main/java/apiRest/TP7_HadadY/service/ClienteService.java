package apiRest.TP7_HadadY.service;

import apiRest.TP7_HadadY.model.Cliente;
import apiRest.TP7_HadadY.repository.ClienteRepository;
import apiRest.TP7_HadadY.exception.RecursoNoEncontradoException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepository repo;

    public ClienteService(ClienteRepository repo) {
        this.repo = repo;
    }

    public Cliente guardarCliente(Cliente c) {
        return repo.save(c);
    }

    public List<Cliente> obtenerTodos() {
        return repo.findAll();
    }

    public Cliente obtenerPorId(Long id) throws RecursoNoEncontradoException {
        return repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado"));
    }

    public void eliminarClientePorId(Long id) throws RecursoNoEncontradoException {
        if (!repo.existsById(id)) throw new RecursoNoEncontradoException("Cliente no existe");
        repo.deleteById(id);
    }

    public Cliente actualizarCliente(Long id, Cliente nuevo) throws RecursoNoEncontradoException {
        Cliente actual = obtenerPorId(id);
        actual.setNombre(nuevo.getNombre());
        actual.setEmpresa(nuevo.getEmpresa());
        return repo.save(actual);
    }
}