package br.com.sistema.notas.repository;

import br.com.sistema.notas.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Optional<Cliente> findByCodigo(Long codigo); // Retorna um objeto que pode ou não existir como cliente

    boolean existsByCodigo(Long codigo); // Spring irá implementar automaticamente
}
