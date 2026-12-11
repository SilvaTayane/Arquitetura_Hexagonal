package br.com.arquitetura.hexagonal.domain.port.in;

import br.com.arquitetura.hexagonal.domain.model.GrupoProduto;
import java.math.BigDecimal;
import java.util.List;

public interface GrupoProdutoUseCase {
    GrupoProduto cadastrarGrupoProduto(String nome, BigDecimal valorDesconto);
    GrupoProduto buscarPorId(Long id);
    List<GrupoProduto> listarTodos();
    GrupoProduto atualizarDesconto(Long id, BigDecimal novoDesconto);
}
