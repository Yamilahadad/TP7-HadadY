package apiRest.TP7_HadadY.repository;

import apiRest.TP7_HadadY.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {}