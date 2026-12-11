package br.com.arquitetura.hexagonal.domain.port.out;

import br.com.arquitetura.hexagonal.domain.model.GrupoProduto;
import java.util.List;
import java.util.Optional;

public interface GrupoProdutoRepositoryPort {
    GrupoProduto salvar(GrupoProduto grupoProduto);
    Optional<GrupoProduto> buscarPorId(Long id);
    List<GrupoProduto> listarTodos();
}
