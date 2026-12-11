package br.com.arquitetura.hexagonal.adapter.out.persistence;

import br.com.arquitetura.hexagonal.domain.model.GrupoProduto;
import br.com.arquitetura.hexagonal.domain.port.out.GrupoProdutoRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class GrupoProdutoPersistenceAdapter implements GrupoProdutoRepositoryPort {

    private final SpringDataGrupoProdutoRepository jpaRepository;

    @Override
    public GrupoProduto salvar(GrupoProduto domain) {
        GrupoProdutoJpaEntity entity = new GrupoProdutoJpaEntity(
                domain.getId(), domain.getNome(), domain.getValorDesconto()
        );
        GrupoProdutoJpaEntity saved = jpaRepository.save(entity);
        return GrupoProduto.reconstituir(saved.getId(), saved.getNome(), saved.getValorDesconto());
    }

    @Override
    public Optional<GrupoProduto> buscarPorId(Long id) {
        return jpaRepository.findById(id)
                .map(e -> GrupoProduto.reconstituir(e.getId(), e.getNome(), e.getValorDesconto()));
    }

    @Override
    public List<GrupoProduto> listarTodos() {
        return jpaRepository.findAll().stream()
                .map(e -> GrupoProduto.reconstituir(e.getId(), e.getNome(), e.getValorDesconto()))
                .toList();
    }
}
