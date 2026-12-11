package br.com.arquitetura.hexagonal.domain.model;

import br.com.arquitetura.hexagonal.domain.exception.RegraNegocioException;
import java.math.BigDecimal;

public class GrupoProduto {

    private final Long id;
    private String nome;
    private BigDecimal valorDesconto;

    public GrupoProduto(Long id, String nome, BigDecimal valorDesconto, BigDecimal descontoMaximoPermitido) {
        if (nome == null || nome.isBlank()) {
            throw new RegraNegocioException("O nome do grupo de produto é obrigatório.");
        }
        validarDesconto(valorDesconto, descontoMaximoPermitido);
        this.id = id;
        this.nome = nome;
        this.valorDesconto = valorDesconto;
    }

    public static GrupoProduto reconstituir(Long id, String nome, BigDecimal valorDesconto) {
        return new GrupoProduto(id, nome, valorDesconto, new BigDecimal("100.00"));
    }

    public void alterarDesconto(BigDecimal novoDesconto, BigDecimal descontoMaximoPermitido) {
        validarDesconto(novoDesconto, descontoMaximoPermitido);
        this.valorDesconto = novoDesconto;
    }

    private void validarDesconto(BigDecimal desconto, BigDecimal maximo) {
        if (desconto == null || desconto.compareTo(BigDecimal.ZERO) < 0) {
            throw new RegraNegocioException("O valor de desconto deve ser maior ou igual a zero.");
        }
        if (desconto.compareTo(maximo) > 0) {
            throw new RegraNegocioException("Desconto excede o teto permitido pelo domínio: " + maximo + "%");
        }
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public BigDecimal getValorDesconto() { return valorDesconto; }
}
