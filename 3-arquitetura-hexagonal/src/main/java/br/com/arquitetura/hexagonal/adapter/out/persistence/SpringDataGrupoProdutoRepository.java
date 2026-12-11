package br.com.arquitetura.hexagonal.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataGrupoProdutoRepository extends JpaRepository<GrupoProdutoJpaEntity, Long> {
}
