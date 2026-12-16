package br.com.sistema.notas.repository;

import br.com.sistema.notas.model.ItemNotaFiscal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemNotaFiscalRepository extends JpaRepository<ItemNotaFiscal, Long> {

    boolean existsByProdutoCodigo(Long codigo);

}
