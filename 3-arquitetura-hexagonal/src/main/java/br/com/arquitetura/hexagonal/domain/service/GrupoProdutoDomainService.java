package br.com.arquitetura.hexagonal.domain.service;

import br.com.arquitetura.hexagonal.domain.exception.RegraNegocioException;
import br.com.arquitetura.hexagonal.domain.model.GrupoProduto;
import br.com.arquitetura.hexagonal.domain.port.in.GrupoProdutoUseCase;
import br.com.arquitetura.hexagonal.domain.port.out.GrupoProdutoRepositoryPort;

import java.math.BigDecimal;
import java.util.List;

public class GrupoProdutoDomainService implements GrupoProdutoUseCase {

    private final GrupoProdutoRepositoryPort repositoryPort;
    private final BigDecimal descontoMaximoPermitido;

    public GrupoProdutoDomainService(GrupoProdutoRepositoryPort repositoryPort, BigDecimal descontoMaximoPermitido) {
        this.repositoryPort = repositoryPort;
        this.descontoMaximoPermitido = descontoMaximoPermitido;
    }

    @Override
    public GrupoProduto cadastrarGrupoProduto(String nome, BigDecimal valorDesconto) {
        GrupoProduto novo = new GrupoProduto(null, nome, valorDesconto, descontoMaximoPermitido);
        return repositoryPort.salvar(novo);
    }

    @Override
    public GrupoProduto buscarPorId(Long id) {
        return repositoryPort.buscarPorId(id)
                .orElseThrow(() -> new RegraNegocioException("Grupo de produto não encontrado: " + id));
    }

    @Override
    public List<GrupoProduto> listarTodos() {
        return repositoryPort.listarTodos();
    }

    @Override
    public GrupoProduto atualizarDesconto(Long id, BigDecimal novoDesconto) {
        GrupoProduto existente = buscarPorId(id);
        existente.alterarDesconto(novoDesconto, descontoMaximoPermitido);
        return repositoryPort.salvar(existente);
    }
}
