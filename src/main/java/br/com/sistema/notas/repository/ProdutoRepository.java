package br.com.sistema.notas.repository;

import br.com.sistema.notas.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    Optional<Produto> findByCodigo(Long codigo); // Retorna um objeto produto que pode ou não existir no banco.

    boolean existsByCodigo(Long codigo);
}
