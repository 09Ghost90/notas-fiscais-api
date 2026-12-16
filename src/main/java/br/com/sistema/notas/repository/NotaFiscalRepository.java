package br.com.sistema.notas.repository;

import br.com.sistema.notas.model.NotaFiscal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NotaFiscalRepository extends JpaRepository<NotaFiscal, Long> {
    Optional<NotaFiscal> findByNumero(Long numero);

    boolean existsByNumero(Long numero);

    List<NotaFiscal> numero(Long numero);
}
